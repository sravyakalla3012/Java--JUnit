package com.seed;

import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class ProductService {

    // Apply discount to single product
    public double applyDiscount(Product product,
                                Function<Product, Double> discountFunction) {
        return discountFunction.apply(product);
    }

    // Apply discount to multiple products using Streams
    public List<Double> applyDiscountToAll(List<Product> products,
                                           Function<Product, Double> discountFunction) {

        return products.stream()
                .map(discountFunction)
                .collect(Collectors.toList());
    }
}