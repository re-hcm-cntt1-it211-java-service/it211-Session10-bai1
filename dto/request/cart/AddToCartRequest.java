package com.example.demo.dto.request.cart;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class AddToCartRequest {
    @NotBlank(message = "CART_USER_ID_REQUIRED")
    private String userId;

    @NotBlank(message = "CART_PRODUCT_ID_REQUIRED")
    private String productId;

    @NotNull(message = "CART_QUANTITY_REQUIRED")
    @Min(value = 1, message = "CART_QUANTITY_INVALID")
    private Integer quantity;
}
