package com.main.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @GetMapping("/public")
    public String publicApi() {
        return "This is public API";
    }

    @GetMapping("/user")
    public String userApi() {
        return "Hello USER, you can access this API";
    }

    @GetMapping("/admin")
    public String adminApi() {
        return "Hello ADMIN, you can access this API";
    }

    @GetMapping("/common")
    public String commonApi() {
        return "Any authenticated user can access this API";
    }
}