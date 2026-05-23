package com.example.ecommerce.controller;

import com.example.ecommerce.dto.OrderRequest;
import com.example.ecommerce.dto.OrderResponse;
import com.example.ecommerce.exception.ResourceNotFoundException;
import com.example.ecommerce.model.User;
import com.example.ecommerce.repository.UserRepository;
import com.example.ecommerce.service.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
@Tag(name = "Order & Payment Gateway API", description = "Endpoints to process checkout orders, view billing statements, and execute sandbox payments.")
public class OrderController {

    private final OrderService orderService;
    private final UserRepository userRepository;

    public OrderController(OrderService orderService, UserRepository userRepository) {
        this.orderService = orderService;
        this.userRepository = userRepository;
    }

    private Long getAuthenticatedUserId(Principal principal) {
        User user = userRepository.findByEmail(principal.getName())
                .orElseThrow(() -> new ResourceNotFoundException("Logged-in user not found."));
        return user.getId();
    }

    @PostMapping
    @Operation(summary = "Checkout active shopping cart", description = "Transitions cart items to an order, locks quantities, and sets up a sandbox Payment Intent.")
    public ResponseEntity<OrderResponse> checkout(Principal principal, @Valid @RequestBody OrderRequest request) {
        Long userId = getAuthenticatedUserId(principal);
        OrderResponse response = orderService.checkout(userId, request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    @Operation(summary = "List order histories", description = "Loads all past checkouts associated with the logged-in profile.")
    public ResponseEntity<List<OrderResponse>> getMyOrders(Principal principal) {
        Long userId = getAuthenticatedUserId(principal);
        return ResponseEntity.ok(orderService.getOrdersByUserId(userId));
    }

    @GetMapping("/{id}")
    @Operation(summary = "View order details", description = "Fetches item summaries, transaction tokens, and fulfillment status by Order ID.")
    public ResponseEntity<OrderResponse> getOrderById(Principal principal, @PathVariable Long id) {
        Long userId = getAuthenticatedUserId(principal);
        return ResponseEntity.ok(orderService.getOrderById(id, userId));
    }

    @PutMapping("/{id}/payment-status")
    @Operation(summary = "Simulate payment completion (Sandbox Helper)", description = "Allows local testing to approve or cancel payments. Simulates Payment Intent status updates from Stripe / Razorpay webhooks.")
    public ResponseEntity<OrderResponse> simulatePaymentWebhook(@PathVariable Long id,
                                                                @RequestParam(required = false) String paymentIntentId,
                                                                @RequestParam String status) {
        OrderResponse response = orderService.updatePaymentStatus(id, paymentIntentId, status);
        return ResponseEntity.ok(response);
    }
}
