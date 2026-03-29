package com.demo.spring.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GreetController {

    @GetMapping("/")
    public String greet() {
        return "Todo Management System is running!";
    }

    @GetMapping("/health")
    public String health() {
        return "OK";
    }
}
