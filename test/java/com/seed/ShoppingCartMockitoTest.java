package com.seed;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.Test;

class ShoppingCartMockitoTest {

    @Test
    void testTenPercentDiscount() {
        DiscountService mockDiscount = mock(DiscountService.class);
        when(mockDiscount.getDiscountPercentage()).thenReturn(10.0);

        ShoppingCartMockito cart = new ShoppingCartMockito(mockDiscount);
        cart.addItem("Item1", 1000);

        assertEquals(900, cart.getTotalPrice());
    }

    @Test
    void testZeroPercentDiscount() {
        DiscountService mockDiscount = mock(DiscountService.class);
        when(mockDiscount.getDiscountPercentage()).thenReturn(0.0);

        ShoppingCartMockito cart = new ShoppingCartMockito(mockDiscount);
        cart.addItem("Item1", 1000);

        assertEquals(1000, cart.getTotalPrice());
    }

    @Test
    void testFiftyPercentDiscount() {
        DiscountService mockDiscount = mock(DiscountService.class);
        when(mockDiscount.getDiscountPercentage()).thenReturn(50.0);

        ShoppingCartMockito cart = new ShoppingCartMockito(mockDiscount);
        cart.addItem("Item1", 2000);

        assertEquals(1000, cart.getTotalPrice());
    }

    @Test
    void testDiscountMethodCalledOnce() {
        DiscountService mockDiscount = mock(DiscountService.class);
        when(mockDiscount.getDiscountPercentage()).thenReturn(10.0);

        ShoppingCartMockito cart = new ShoppingCartMockito(mockDiscount);
        cart.addItem("Item1", 1000);

        cart.getTotalPrice();

        verify(mockDiscount, times(1)).getDiscountPercentage();
    }

    @Test
    void testMultipleItemsWithDiscount() {
        DiscountService mockDiscount = mock(DiscountService.class);
        when(mockDiscount.getDiscountPercentage()).thenReturn(20.0);

        ShoppingCartMockito cart = new ShoppingCartMockito(mockDiscount);
        cart.addItem("Item1", 1000);
        cart.addItem("Item2", 500);

        assertEquals(1200, cart.getTotalPrice()); 
        // 1500 total - 20% = 1200
    }
}