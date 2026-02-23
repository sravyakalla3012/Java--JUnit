package com.seed;

import java.util.HashMap;
import java.util.Map;
public class ShoppingCartMockito {

    private Map<String, Double> items = new HashMap<>();
    private DiscountService discountService;

    // Constructor Injection
    public ShoppingCartMockito(DiscountService discountService) {
        this.discountService = discountService;
    }

    public void addItem(String item, double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
        items.put(item, price);
    }

    public void removeItem(String item) {
        if (!items.containsKey(item)) {
            throw new IllegalArgumentException("Item not found");
        }
        items.remove(item);
    }

    public double getTotalPrice() {
        double total = 0;
        for (double price : items.values()) {
            total += price;
        }

        double discount = discountService.getDiscountPercentage();
        return total - (total * discount / 100);
    }
}