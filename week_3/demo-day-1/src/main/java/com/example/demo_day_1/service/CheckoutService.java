package com.example.demo_day_1.service;

import org.springframework.stereotype.Service;

@Service
public class CheckoutService {

    private final InventoryService inventoryService;

    // Constructor Injection (No @Autowired annotation needed)
    public CheckoutService(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    public String borrowBook(String user, String bookTitle) {
        if (!inventoryService.isAvailable(bookTitle)) {
            return "Sorry " + user + ", '" + bookTitle + "' is currently out of stock.";
        }

        inventoryService.reduceStock(bookTitle);
        return "Success! " + user + " checked out '" + bookTitle + "'.";
    }
}
