package com.example.ecommerce.controller;

import com.example.ecommerce.dto.CartItemRequest;
import com.example.ecommerce.exception.ResourceNotFoundException;
import com.example.ecommerce.model.Cart;
import com.example.ecommerce.model.User;
import com.example.ecommerce.repository.UserRepository;
import com.example.ecommerce.service.CartService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@RequestMapping("/api/cart")
@Tag(name = "Shopping Cart API", description = "Endpoints for managing products, adjusting quantities, and evaluating cart sums.")
public class CartController {

    private final CartService cartService;
    private final UserRepository userRepository;

    public CartController(CartService cartService, UserRepository userRepository) {
        this.cartService = cartService;
        this.userRepository = userRepository;
    }

    private Long getAuthenticatedUserId(Principal principal) {
        User user = userRepository.findByEmail(principal.getName())
                .orElseThrow(() -> new ResourceNotFoundException("Logged-in user not found."));
        return user.getId();
    }

    @GetMapping
    @Operation(summary = "Get user's shopping cart", description = "Loads active items in cart and auto-calculates total order amount.")
    public ResponseEntity<Cart> getCart(Principal principal) {
        Long userId = getAuthenticatedUserId(principal);
        return ResponseEntity.ok(cartService.getCartByUserId(userId));
    }

    @PostMapping("/items")
    @Operation(summary = "Add item to cart", description = "Adds a product line. Increases quantity if item already exists.")
    public ResponseEntity<Cart> addItemToCart(Principal principal, @Valid @RequestBody CartItemRequest request) {
        Long userId = getAuthenticatedUserId(principal);
        return ResponseEntity.ok(cartService.addItemToCart(userId, request));
    }

    @PutMapping("/items/{itemId}")
    @Operation(summary = "Update item quantity in cart", description = "Overwrites specific cart line item quantity.")
    public ResponseEntity<Cart> updateCartItemQuantity(Principal principal,
                                                       @PathVariable Long itemId,
                                                       @RequestParam Integer quantity) {
        Long userId = getAuthenticatedUserId(principal);
        return ResponseEntity.ok(cartService.updateCartItemQuantity(userId, itemId, quantity));
    }

    @DeleteMapping("/items/{itemId}")
    @Operation(summary = "Remove item from cart", description = "Purges item line from shopping cart completely.")
    public ResponseEntity<Cart> removeItemFromCart(Principal principal, @PathVariable Long itemId) {
        Long userId = getAuthenticatedUserId(principal);
        return ResponseEntity.ok(cartService.removeItemFromCart(userId, itemId));
    }
}
