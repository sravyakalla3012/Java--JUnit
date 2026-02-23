package com.seed;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class ShoppingCartTest {

    @Test
    void testAddItemIncreasesTotal() {
        ShoppingCart cart = new ShoppingCart();
        cart.addItem("Laptop", 50000);
        cart.addItem("Mouse", 1000);
        assertEquals(51000, cart.getTotalPrice());
    }

    @Test
    void testRemoveItemDecreasesTotal() {
        ShoppingCart cart = new ShoppingCart();
        cart.addItem("Phone", 20000);
        cart.addItem("Charger", 1000);
        cart.removeItem("Charger");
        assertEquals(20000, cart.getTotalPrice());
    }

    @Test
    void testRemoveNonExistentItemThrowsException() {
        ShoppingCart cart = new ShoppingCart();
        cart.addItem("Book", 500);
        assertThrows(IllegalArgumentException.class, () -> {
            cart.removeItem("Pen");
        });
    }

    @Test
    void testMultipleItemsTotal() {
        ShoppingCart cart = new ShoppingCart();
        cart.addItem("Item1", 100);
        cart.addItem("Item2", 200);
        cart.addItem("Item3", 300);
        assertEquals(600, cart.getTotalPrice());
    }

    @Test
    void testEmptyCartTotalIsZero() {
        ShoppingCart cart = new ShoppingCart();
        assertEquals(0, cart.getTotalPrice());
    }
}