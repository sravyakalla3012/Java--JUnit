package com.seed;

import static org.junit.jupiter.api.Assertions.*;
import java.util.*;
import org.junit.jupiter.api.Test;

class OrderServiceTest {

    OrderService service = new OrderService();

    // 1️⃣ Verify total price calculated correctly
    @Test
    void testTotalPriceCalculation() {

        List<Order> orders = Arrays.asList(
                new Order(100),
                new Order(200),
                new Order(300)
        );

        double total = service.calculateTotal(orders);

        assertEquals(600, total);
    }

    // 2️⃣ Ensure orders above threshold are filtered correctly
    @Test
    void testFilterAboveThreshold() {

        List<Order> orders = Arrays.asList(
                new Order(100),
                new Order(500),
                new Order(300)
        );

        List<Order> result =
                service.filterAboveThreshold(orders, 250);

        assertEquals(2, result.size());
    }

    // 3️⃣ Verify behavior when no orders exist
    @Test
    void testNoOrdersExist() {

        double total = service.calculateTotal(Collections.emptyList());

        assertEquals(0, total);
    }

    // 4️⃣ Check multiple orders aggregated correctly
    @Test
    void testMultipleOrdersAggregation() {

        List<Order> orders = Arrays.asList(
                new Order(50),
                new Order(150),
                new Order(200)
        );

        assertEquals(400, service.calculateTotal(orders));
    }

    // 5️⃣ Ensure negative order values handled properly
    @Test
    void testNegativeOrderValues() {

        List<Order> orders = Arrays.asList(
                new Order(-100),
                new Order(200)
        );

        double total = service.calculateTotal(orders);

        assertEquals(100, total);
    }
}