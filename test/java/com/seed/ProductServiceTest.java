package com.seed;

import static org.junit.jupiter.api.Assertions.*;
import java.util.*;
import java.util.function.Function;
import org.junit.jupiter.api.Test;

class ProductServiceTest {

    ProductService service = new ProductService();

    // 1️⃣ Verify 10% discount applied correctly
    @Test
    void testTenPercentDiscount() {

        Product p = new Product("Laptop", 1000);

        Function<Product, Double> discount =
                product -> product.getPrice() * 0.9;

        double result = service.applyDiscount(p, discount);

        assertEquals(900, result);
    }

    // 2️⃣ Ensure 0% discount returns original price
    @Test
    void testZeroPercentDiscount() {

        Product p = new Product("Laptop", 1000);

        Function<Product, Double> discount =
                product -> product.getPrice();

        double result = service.applyDiscount(p, discount);

        assertEquals(1000, result);
    }

    // 3️⃣ Negative price should throw exception
    @Test
    void testNegativePriceThrowsException() {

        assertThrows(IllegalArgumentException.class,
                () -> new Product("Laptop", -100));
    }

    // 4️⃣ Multiple products discounted using Streams
    @Test
    void testMultipleProductsDiscount() {

        List<Product> products = Arrays.asList(
                new Product("A", 100),
                new Product("B", 200)
        );

        Function<Product, Double> discount =
                product -> product.getPrice() * 0.9;

        List<Double> result =
                service.applyDiscountToAll(products, discount);

        assertEquals(Arrays.asList(90.0, 180.0), result);
    }

    // 5️⃣ Discount function can be swapped dynamically
    @Test
    void testDynamicDiscountFunction() {

        Product p = new Product("Phone", 1000);

        Function<Product, Double> twentyPercent =
                product -> product.getPrice() * 0.8;

        double result = service.applyDiscount(p, twentyPercent);

        assertEquals(800, result);
    }
}