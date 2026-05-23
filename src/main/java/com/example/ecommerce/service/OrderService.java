package com.example.ecommerce.service;

import com.example.ecommerce.dto.OrderRequest;
import com.example.ecommerce.dto.OrderResponse;
import com.example.ecommerce.exception.BadRequestException;
import com.example.ecommerce.exception.ResourceNotFoundException;
import com.example.ecommerce.model.*;
import com.example.ecommerce.repository.OrderRepository;
import com.example.ecommerce.repository.ProductRepository;
import com.example.ecommerce.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final CartService cartService;
    private final PaymentService paymentService;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public OrderService(OrderRepository orderRepository,
                        CartService cartService,
                        PaymentService paymentService,
                        ProductRepository productRepository,
                        UserRepository userRepository) {
        this.orderRepository = orderRepository;
        this.cartService = cartService;
        this.paymentService = paymentService;
        this.productRepository = productRepository;
        this.userRepository = userRepository;
    }

    // Atomic Checkout Flow
    @Transactional
    public OrderResponse checkout(Long userId, OrderRequest request) {
        Cart cart = cartService.getCartByUserId(userId);
        
        if (cart.getItems() == null || cart.getItems().isEmpty()) {
            throw new BadRequestException("Cannot checkout an empty cart.");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));

        BigDecimal totalAmount = cart.getTotalAmount();

        Order order = Order.builder()
                .user(user)
                .shippingAddress(request.getShippingAddress())
                .paymentMethod(request.getPaymentMethod().toUpperCase())
                .status(OrderStatus.PENDING)
                .totalAmount(totalAmount)
                .build();

        List<OrderItem> orderItems = new ArrayList<>();
        for (CartItem cartItem : cart.getItems()) {
            Product product = cartItem.getProduct();
            
            // Check stock limits (protecting database transactional integrity)
            if (product.getStockQuantity() < cartItem.getQuantity()) {
                throw new BadRequestException("Product " + product.getName() + " is out of stock.");
            }

            // Deduct inventory stock
            product.setStockQuantity(product.getStockQuantity() - cartItem.getQuantity());
            productRepository.save(product);

            // Establish historical price snapshot in OrderItem
            OrderItem orderItem = OrderItem.builder()
                    .order(order)
                    .product(product)
                    .quantity(cartItem.getQuantity())
                    .priceAtPurchase(product.getPrice())
                    .build();

            orderItems.add(orderItem);
        }

        order.setItems(orderItems);

        // Initiate Sandbox Payment
        String paymentIntentId = null;
        String clientSecret = null;
        
        if ("STRIPE".equalsIgnoreCase(request.getPaymentMethod())) {
            Map<String, String> stripePayment = paymentService.createStripePaymentIntent(totalAmount);
            paymentIntentId = stripePayment.get("id");
            clientSecret = stripePayment.get("clientSecret");
        } else if ("RAZORPAY".equalsIgnoreCase(request.getPaymentMethod())) {
            Map<String, String> razorpayPayment = paymentService.createRazorpayOrder(totalAmount);
            paymentIntentId = razorpayPayment.get("id");
        } else {
            throw new BadRequestException("Unsupported payment method. Use STRIPE or RAZORPAY.");
        }

        order.setPaymentIntentId(paymentIntentId);
        Order savedOrder = orderRepository.save(order);

        // Empty the user's shopping cart post successful checkout
        cartService.clearCart(cart);

        return mapToOrderResponse(savedOrder, clientSecret);
    }

    public List<OrderResponse> getOrdersByUserId(Long userId) {
        return orderRepository.findByUserId(userId).stream()
                .map(order -> mapToOrderResponse(order, null))
                .collect(Collectors.toList());
    }

    public OrderResponse getOrderById(Long orderId, Long userId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + orderId));

        if (!order.getUser().getId().equals(userId)) {
            throw new BadRequestException("Unauthorized access to requested order details.");
        }

        return mapToOrderResponse(order, null);
    }

    @Transactional
    public OrderResponse updatePaymentStatus(Long orderId, String paymentIntentId, String newStatus) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + orderId));

        try {
            order.setStatus(OrderStatus.valueOf(newStatus.toUpperCase()));
            if (paymentIntentId != null) {
                order.setPaymentIntentId(paymentIntentId);
            }
            Order updatedOrder = orderRepository.save(order);
            return mapToOrderResponse(updatedOrder, null);
        } catch (IllegalArgumentException e) {
            throw new BadRequestException("Invalid status option: " + newStatus);
        }
    }

    private OrderResponse mapToOrderResponse(Order order, String clientSecret) {
        List<OrderResponse.OrderItemDto> itemDtos = order.getItems().stream()
                .map(item -> OrderResponse.OrderItemDto.builder()
                        .productId(item.getProduct().getId())
                        .productName(item.getProduct().getName())
                        .quantity(item.getQuantity())
                        .priceAtPurchase(item.getPriceAtPurchase())
                        .build())
                .collect(Collectors.toList());

        return OrderResponse.builder()
                .id(order.getId())
                .userId(order.getUser().getId())
                .totalAmount(order.getTotalAmount())
                .shippingAddress(order.getShippingAddress())
                .status(order.getStatus().name())
                .paymentMethod(order.getPaymentMethod())
                .paymentIntentId(order.getPaymentIntentId())
                .paymentClientSecret(clientSecret)
                .createdAt(order.getCreatedAt())
                .items(itemDtos)
                .build();
    }
}
