package com.example.ecommerce.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class OrderResponse {
    private Long id;
    private Long userId;
    private BigDecimal totalAmount;
    private String shippingAddress;
    private String status;
    private String paymentMethod;
    private String paymentIntentId;
    private String paymentClientSecret;
    private LocalDateTime createdAt;
    private List<OrderItemDto> items;

    // Default constructor
    public OrderResponse() {
    }

    // All-args constructor
    public OrderResponse(Long id, Long userId, BigDecimal totalAmount, String shippingAddress, String status, String paymentMethod, String paymentIntentId, String paymentClientSecret, LocalDateTime createdAt, List<OrderItemDto> items) {
        this.id = id;
        this.userId = userId;
        this.totalAmount = totalAmount;
        this.shippingAddress = shippingAddress;
        this.status = status;
        this.paymentMethod = paymentMethod;
        this.paymentIntentId = paymentIntentId;
        this.paymentClientSecret = paymentClientSecret;
        this.createdAt = createdAt;
        this.items = items;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getShippingAddress() {
        return shippingAddress;
    }

    public void setShippingAddress(String shippingAddress) {
        this.shippingAddress = shippingAddress;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getPaymentIntentId() {
        return paymentIntentId;
    }

    public void setPaymentIntentId(String paymentIntentId) {
        this.paymentIntentId = paymentIntentId;
    }

    public String getPaymentClientSecret() {
        return paymentClientSecret;
    }

    public void setPaymentClientSecret(String paymentClientSecret) {
        this.paymentClientSecret = paymentClientSecret;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public List<OrderItemDto> getItems() {
        return items;
    }

    public void setItems(List<OrderItemDto> items) {
        this.items = items;
    }

    // Nested OrderItemDto
    public static class OrderItemDto {
        private Long productId;
        private String productName;
        private Integer quantity;
        private BigDecimal priceAtPurchase;

        // Default constructor
        public OrderItemDto() {
        }

        // All-args constructor
        public OrderItemDto(Long productId, String productName, Integer quantity, BigDecimal priceAtPurchase) {
            this.productId = productId;
            this.productName = productName;
            this.quantity = quantity;
            this.priceAtPurchase = priceAtPurchase;
        }

        // Getters and Setters
        public Long getProductId() {
            return productId;
        }

        public void setProductId(Long productId) {
            this.productId = productId;
        }

        public String getProductName() {
            return productName;
        }

        public void setProductName(String productName) {
            this.productName = productName;
        }

        public Integer getQuantity() {
            return quantity;
        }

        public void setQuantity(Integer quantity) {
            this.quantity = quantity;
        }

        public BigDecimal getPriceAtPurchase() {
            return priceAtPurchase;
        }

        public void setPriceAtPurchase(BigDecimal priceAtPurchase) {
            this.priceAtPurchase = priceAtPurchase;
        }

        // Builder
        public static OrderItemDtoBuilder builder() {
            return new OrderItemDtoBuilder();
        }

        public static class OrderItemDtoBuilder {
            private Long productId;
            private String productName;
            private Integer quantity;
            private BigDecimal priceAtPurchase;

            public OrderItemDtoBuilder productId(Long productId) {
                this.productId = productId;
                return this;
            }

            public OrderItemDtoBuilder productName(String productName) {
                this.productName = productName;
                return this;
            }

            public OrderItemDtoBuilder quantity(Integer quantity) {
                this.quantity = quantity;
                return this;
            }

            public OrderItemDtoBuilder priceAtPurchase(BigDecimal priceAtPurchase) {
                this.priceAtPurchase = priceAtPurchase;
                return this;
            }

            public OrderItemDto build() {
                return new OrderItemDto(productId, productName, quantity, priceAtPurchase);
            }
        }
    }

    // Standard Builder Pattern
    public static OrderResponseBuilder builder() {
        return new OrderResponseBuilder();
    }

    public static class OrderResponseBuilder {
        private Long id;
        private Long userId;
        private BigDecimal totalAmount;
        private String shippingAddress;
        private String status;
        private String paymentMethod;
        private String paymentIntentId;
        private String paymentClientSecret;
        private LocalDateTime createdAt;
        private List<OrderItemDto> items;

        public OrderResponseBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public OrderResponseBuilder userId(Long userId) {
            this.userId = userId;
            return this;
        }

        public OrderResponseBuilder totalAmount(BigDecimal totalAmount) {
            this.totalAmount = totalAmount;
            return this;
        }

        public OrderResponseBuilder shippingAddress(String shippingAddress) {
            this.shippingAddress = shippingAddress;
            return this;
        }

        public OrderResponseBuilder status(String status) {
            this.status = status;
            return this;
        }

        public OrderResponseBuilder paymentMethod(String paymentMethod) {
            this.paymentMethod = paymentMethod;
            return this;
        }

        public OrderResponseBuilder paymentIntentId(String paymentIntentId) {
            this.paymentIntentId = paymentIntentId;
            return this;
        }

        public OrderResponseBuilder paymentClientSecret(String paymentClientSecret) {
            this.paymentClientSecret = paymentClientSecret;
            return this;
        }

        public OrderResponseBuilder createdAt(LocalDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        public OrderResponseBuilder items(List<OrderItemDto> items) {
            this.items = items;
            return this;
        }

        public OrderResponse build() {
            return new OrderResponse(id, userId, totalAmount, shippingAddress, status, paymentMethod, paymentIntentId, paymentClientSecret, createdAt, items);
        }
    }
}
