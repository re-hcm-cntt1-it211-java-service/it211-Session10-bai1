package com.example.demo.service;

import com.example.demo.dto.request.cart.AddToCartRequest;
import com.example.demo.enity.CartItem;

import java.util.List;

public interface CartService {
    public CartItem addToCart(AddToCartRequest request);

    public List<CartItem> getCartByUser(String userId);
}
