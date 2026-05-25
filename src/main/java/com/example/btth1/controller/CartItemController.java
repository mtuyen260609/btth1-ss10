package com.example.btth1.controller;

import com.example.btth1.model.dto.CartItemCreateDTO;
import com.example.btth1.model.entity.CartItem;
import com.example.btth1.service.CartItemService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
@Slf4j
@Validated
public class CartItemController {
    private final CartItemService cartItemService;

    @PostMapping("/add")
    public ResponseEntity<CartItem> addCartItem(@Valid @RequestBody CartItemCreateDTO request) {
        log.info("Received add cart request userId={} productId={} quantity={}",
                request.getUserId(), request.getProductId(), request.getQuantity());
        CartItem cartItem = cartItemService.addToCart(request);
        log.info("Add cart request succeeded id={}", cartItem.getId());
        return ResponseEntity.status(HttpStatus.CREATED).body(cartItem);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<List<CartItem>> getCartByUserId(@PathVariable @NotBlank String userId) {
        log.info("Received get cart request userId={}", userId);
        List<CartItem> cartItems = cartItemService.getCartByUserId(userId);
        log.info("Get cart request succeeded userId={} totalItems={}", userId, cartItems.size());
        return ResponseEntity.ok(cartItems);
    }

    @GetMapping
    public ResponseEntity<List<CartItem>> getAllCartItems() {
        log.info("Received get all cart items request");
        List<CartItem> cartItems = cartItemService.getAllCartItems();
        log.info("Get all cart items request succeeded totalItems={}", cartItems.size());
        return ResponseEntity.ok(cartItems);
    }

    @GetMapping("/item/{id}")
    public ResponseEntity<CartItem> getCartItemById(@PathVariable Long id) {
        log.info("Received get cart item request id={}", id);
        CartItem cartItem = cartItemService.getCartItemById(id);
        log.info("Get cart item request succeeded id={}", id);
        return ResponseEntity.ok(cartItem);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CartItem> updateCartItem(
            @PathVariable Long id,
            @Valid @RequestBody CartItemCreateDTO request) {
        log.info("Received update cart item request id={} userId={} productId={} quantity={}",
                id, request.getUserId(), request.getProductId(), request.getQuantity());
        CartItem cartItem = cartItemService.updateCartItem(id, request);
        log.info("Update cart item request succeeded id={}", id);
        return ResponseEntity.ok(cartItem);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCartItem(@PathVariable Long id) {
        log.info("Received delete cart item request id={}", id);
        cartItemService.deleteCartItem(id);
        log.info("Delete cart item request succeeded id={}", id);
        return ResponseEntity.noContent().build();
    }
}
