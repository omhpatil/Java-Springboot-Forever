package com.main.controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @GetMapping("/public")
    public String publicApi() {

        return "This is public API";
    }

    @GetMapping("/user")
    public String userApi(Authentication authentication) {

        return "Hello " +
                authentication.getName() +
                ", you are authenticated using JWT";
    }
}