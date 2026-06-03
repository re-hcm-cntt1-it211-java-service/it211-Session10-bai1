package com.example.demo.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@RequiredArgsConstructor
@Getter
public enum CommonErrorCode implements ErrorCode {
    // COMMON: 9000x
    INVALID_REQUEST(90001, "Request body is empty or invalid", HttpStatus.BAD_REQUEST),
    INTERNAL_ERROR(90002, "Internal server error", HttpStatus.INTERNAL_SERVER_ERROR);

    private final int code;
    private final String message;
    private final HttpStatus httpStatus;
}
