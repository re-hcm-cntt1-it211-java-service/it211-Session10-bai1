package com.example.demo.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum CartErrorCode implements ErrorCode {
    // 2001x
    CART_USER_ID_REQUIRED(20011, "User id is required", HttpStatus.BAD_REQUEST),

    CART_PRODUCT_ID_REQUIRED(20012, "Product id is required", HttpStatus.BAD_REQUEST),

    CART_QUANTITY_INVALID(20013, "Quantity must be at least 1", HttpStatus.UNPROCESSABLE_CONTENT),
    CART_QUANTITY_REQUIRED(20014, "Product quantity is required", HttpStatus.BAD_REQUEST);


    private final int code;
    private final String message;
    private final HttpStatus httpStatus;
}
