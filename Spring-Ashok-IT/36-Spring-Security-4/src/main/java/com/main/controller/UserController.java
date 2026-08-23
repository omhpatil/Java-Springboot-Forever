package com.main.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @GetMapping("/")
    public String home() {
        return "Welcome to OAuth2 Demo";
    }

    @GetMapping("/public")
    public String publicApi() {
        return "This API is public";
    }

    @GetMapping("/user")
    public String user(
            @AuthenticationPrincipal OAuth2User user) {

        return "Welcome " + user.getAttribute("name")
                + ", Email: "
                + user.getAttribute("email");
    }
}