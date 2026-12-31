package com.example.demo_day_1.controller;

import com.example.demo_day_1.service.CheckoutService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LibraryController {

    private final CheckoutService checkoutService;

    // Constructor Injection
    public LibraryController(CheckoutService checkoutService) {
        this.checkoutService = checkoutService;
    }

    @GetMapping("/checkout")
    public String checkout(@RequestParam String user, @RequestParam String book) {
        return checkoutService.borrowBook(user, book);
    }
}
