package com.example.demo.service.impl;

import com.example.demo.dto.request.cart.AddToCartRequest;
import com.example.demo.enity.CartItem;
import com.example.demo.repository.CartRepository;
import com.example.demo.service.CartService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Slf4j
public class CartServiceImpl implements CartService {
    private final CartRepository cartRepository;

    @Override
    public CartItem addToCart(AddToCartRequest request) {

        log.info(
                "Add product to cart: userId={}, productId={}, quantity={}",
                request.getUserId(),
                request.getProductId(),
                request.getQuantity()
        );

        Optional<CartItem> existingItem =
                cartRepository.findByUserIdAndProductId(
                        request.getUserId(),
                        request.getProductId()
                );

        if (existingItem.isPresent()) {

            CartItem item = existingItem.get();

            item.setQuantity(
                    item.getQuantity() + request.getQuantity()
            );

            CartItem saved = cartRepository.save(item);

            log.info(
                    "Updated quantity successfully: id={}, quantity={}",
                    saved.getId(),
                    saved.getQuantity()
            );

            return saved;
        }

        CartItem newItem = CartItem.builder()
                .userId(request.getUserId())
                .productId(request.getProductId())
                .quantity(request.getQuantity())
                .build();

        CartItem saved = cartRepository.save(newItem);

        log.info(
                "Created new cart item successfully: id={}",
                saved.getId()
        );

        return saved;
    }

    @Override
    public List<CartItem> getCartByUser(String userId) {

        log.info("Get cart by userId={}", userId);

        return cartRepository.findByUserId(userId);
    }
}
