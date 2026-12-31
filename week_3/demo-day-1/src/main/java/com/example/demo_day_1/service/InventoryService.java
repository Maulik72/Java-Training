package com.example.demo_day_1.service;

import org.springframework.stereotype.Component;
import java.util.HashMap;
import java.util.Map;

@Component
public class InventoryService {

    private final Map<String, Integer> bookStock = new HashMap<>();

    public InventoryService() {
        // Pre-populate with sample books
        bookStock.put("Clean Code", 3);
        bookStock.put("Effective Java", 1);
        bookStock.put("Spring in Action", 0);
    }

    public boolean isAvailable(String title) {
        return bookStock.getOrDefault(title, 0) > 0;
    }

    public void reduceStock(String title) {
        int currentStock = bookStock.getOrDefault(title, 0);
        if (currentStock > 0) {
            bookStock.put(title, currentStock - 1);
        }
    }
}
