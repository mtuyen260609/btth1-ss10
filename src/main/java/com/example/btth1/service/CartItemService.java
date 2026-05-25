package com.example.btth1.service;

import com.example.btth1.model.dto.CartItemCreateDTO;
import com.example.btth1.model.entity.CartItem;
import com.example.btth1.repository.CartItemRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CartItemService {
    private final CartItemRepository cartItemRepository;

    public CartItem addToCart(CartItemCreateDTO request) {
        log.info("Processing add to cart userId={} productId={} quantity={}",
                request.getUserId(), request.getProductId(), request.getQuantity());

        CartItem cartItem = cartItemRepository.findByUserIdAndProductId(
                        request.getUserId(),
                        request.getProductId())
                .map(existingItem -> {
                    int newQuantity = existingItem.getQuantity() + request.getQuantity();
                    existingItem.setQuantity(newQuantity);
                    log.info("Product already exists in cart id={} newQuantity={}",
                            existingItem.getId(), newQuantity);
                    return existingItem;
                })
                .orElseGet(() -> {
                    log.info("Creating new cart item userId={} productId={}",
                            request.getUserId(), request.getProductId());
                    return CartItem.builder()
                            .userId(request.getUserId())
                            .productId(request.getProductId())
                            .quantity(request.getQuantity())
                            .build();
                });

        CartItem savedItem = cartItemRepository.save(cartItem);
        log.info("Add to cart completed id={} userId={} productId={} quantity={}",
                savedItem.getId(), savedItem.getUserId(), savedItem.getProductId(), savedItem.getQuantity());
        return savedItem;
    }

    public List<CartItem> getCartByUserId(String userId) {
        log.info("Getting cart items userId={}", userId);
        List<CartItem> cartItems = cartItemRepository.findByUserId(userId);
        log.info("Get cart completed userId={} totalItems={}", userId, cartItems.size());
        return cartItems;
    }

    public List<CartItem> getAllCartItems() {
        log.info("Getting all cart items");
        List<CartItem> cartItems = cartItemRepository.findAll();
        log.info("Get all cart items completed totalItems={}", cartItems.size());
        return cartItems;
    }

    public CartItem getCartItemById(Long id) {
        log.info("Getting cart item id={}", id);
        CartItem cartItem = cartItemRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Cart item not found"));
        log.info("Get cart item completed id={}", id);
        return cartItem;
    }

    public CartItem updateCartItem(Long id, CartItemCreateDTO request) {
        log.info("Updating cart item id={} userId={} productId={} quantity={}",
                id, request.getUserId(), request.getProductId(), request.getQuantity());
        CartItem cartItem = getCartItemById(id);
        cartItem.setUserId(request.getUserId());
        cartItem.setProductId(request.getProductId());
        cartItem.setQuantity(request.getQuantity());
        CartItem updatedItem = cartItemRepository.save(cartItem);
        log.info("Update cart item completed id={}", updatedItem.getId());
        return updatedItem;
    }

    public void deleteCartItem(Long id) {
        log.info("Deleting cart item id={}", id);
        CartItem cartItem = getCartItemById(id);
        cartItemRepository.delete(cartItem);
        log.info("Delete cart item completed id={}", id);
    }
}
