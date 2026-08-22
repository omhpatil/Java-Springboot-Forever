package com.main.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

    @GetMapping("/")
    public String home() {
        return "Hey, let's learn spring security";
    }

    @GetMapping("/login-check")
    public String loginCheck() {
        return "Login Successfully!!";
    }

    @GetMapping("/balance")
    public String balanceCheck() {
        return "Your balance is 1234.00";
    }

    @GetMapping("/transfer")
    public String transferMoney() {
        return "Transferring Money";
    }

    @GetMapping("/contact-us")
    public String contactUs() {
        return "Contact-Us at patilom887@gmail.com";
    }
}