package com.demo.spring.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
public class TodoResourceException extends RuntimeException {

    public TodoResourceException(String message) {
        super(message);
    }

    public TodoResourceException(String message, Throwable cause) {
        super(message, cause);
    }
}
