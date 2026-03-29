package com.demo.spring.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class TodoFoundException extends RuntimeException {

    public TodoFoundException(String message) {
        super(message);
    }

    public TodoFoundException(Long id) {
        super("Todo already exists with id: " + id);
    }
}
