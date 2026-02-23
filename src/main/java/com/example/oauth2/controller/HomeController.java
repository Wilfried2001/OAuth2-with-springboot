package com.example.oauth2.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
    @GetMapping("/")
    public String home() {
        return "Welcome to the Home Page!";
    }
    @GetMapping("/secured")
    public String secured() {
        return "Welcome to the Secured Page!";
    }
}
