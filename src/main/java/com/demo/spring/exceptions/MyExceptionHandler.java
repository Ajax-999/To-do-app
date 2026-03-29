package com.demo.spring.exceptions;

import com.demo.spring.util.ResponseMessage;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class MyExceptionHandler {

    @ExceptionHandler(TodoNotFoundException.class)
    public ResponseEntity<ResponseMessage> handleTodoNotFound(TodoNotFoundException ex) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(new ResponseMessage(ex.getMessage()));
    }

    @ExceptionHandler(TodoFoundException.class)
    public ResponseEntity<ResponseMessage> handleTodoFound(TodoFoundException ex) {
        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(new ResponseMessage(ex.getMessage()));
    }

    @ExceptionHandler(TodoResourceException.class)
    public ResponseEntity<ResponseMessage> handleTodoResource(TodoResourceException ex) {
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ResponseMessage(ex.getMessage()));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ResponseMessage> handleGeneral(Exception ex) {
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ResponseMessage("An unexpected error occurred: " + ex.getMessage()));
    }
}
