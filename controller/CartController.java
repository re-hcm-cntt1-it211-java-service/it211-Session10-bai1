package com.example.demo.controller;

import com.example.demo.dto.request.cart.AddToCartRequest;
import com.example.demo.enity.CartItem;
import com.example.demo.service.CartService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/cart")
@RestController
@RequiredArgsConstructor
@Slf4j
public class CartController {
    private final CartService cartService;

    @PostMapping("/add")
    public ResponseEntity<CartItem> addToCart(
            @Valid @RequestBody AddToCartRequest request
    ) {

        log.info(
                "Received add cart request: userId={}, productId={}",
                request.getUserId(),
                request.getProductId()
        );

        return ResponseEntity.ok(
                cartService.addToCart(request)
        );
    }

    @GetMapping("/{userId}")
    public ResponseEntity<List<CartItem>> getCart(
            @PathVariable String userId
    ) {

        log.info("Received get cart request: userId={}", userId);

        return ResponseEntity.ok(
                cartService.getCartByUser(userId)
        );
    }
}
