package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String helloWorld() {
        return "Hello World";
    }

    @GetMapping("/user")
    public Map<String, String> getUser() {
        return Map.of(
                "name", "Salma",
                "role", "Spring Developer");
    }
}
