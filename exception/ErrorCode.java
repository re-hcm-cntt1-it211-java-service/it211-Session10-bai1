package com.example.demo.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

//@Getter
//@RequiredArgsConstructor
public interface ErrorCode {
    int getCode();
    String getMessage();
    HttpStatus getHttpStatus();
}
