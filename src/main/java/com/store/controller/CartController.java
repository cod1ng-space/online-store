package com.store.controller;

import com.store.dto.AddToCartRequest;
import com.store.dto.CartDto;
import com.store.dto.UpdateCartItemRequest;
import com.store.service.CartService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
@Tag(name = "Cart", description = "Shopping cart management API")
public class CartController {

    private final CartService cartService;

    @GetMapping("/customer/{customerId}")
    @Operation(summary = "Get cart", description = "Get shopping cart for a customer")
    public ResponseEntity<CartDto> getCart(@PathVariable Long customerId) {
        CartDto cart = cartService.getCartByCustomerId(customerId);
        return ResponseEntity.ok(cart);
    }

    @PostMapping("/customer/{customerId}/items")
    @Operation(summary = "Add item to cart", description = "Add a product to the shopping cart")
    public ResponseEntity<CartDto> addItemToCart(
            @PathVariable Long customerId,
            @Valid @RequestBody AddToCartRequest request) {
        CartDto cart = cartService.addItemToCart(customerId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(cart);
    }

    @PutMapping("/customer/{customerId}/items/{itemId}")
    @Operation(summary = "Update cart item", description = "Update quantity of an item in the cart")
    public ResponseEntity<CartDto> updateCartItem(
            @PathVariable Long customerId,
            @PathVariable Long itemId,
            @Valid @RequestBody UpdateCartItemRequest request) {
        CartDto cart = cartService.updateCartItem(customerId, itemId, request);
        return ResponseEntity.ok(cart);
    }

    @DeleteMapping("/customer/{customerId}/items/{itemId}")
    @Operation(summary = "Remove item from cart", description = "Remove an item from the shopping cart")
    public ResponseEntity<CartDto> removeItemFromCart(
            @PathVariable Long customerId,
            @PathVariable Long itemId) {
        CartDto cart = cartService.removeItemFromCart(customerId, itemId);
        return ResponseEntity.ok(cart);
    }

    @DeleteMapping("/customer/{customerId}")
    @Operation(summary = "Clear cart", description = "Remove all items from the shopping cart")
    public ResponseEntity<Void> clearCart(@PathVariable Long customerId) {
        cartService.clearCart(customerId);
        return ResponseEntity.noContent().build();
    }
}
