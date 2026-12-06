package org.example;

import java.util.HashMap;
import java.util.Map;

public class Cart {
    private final Map<Product, Integer> products = new HashMap<>();

    public void addProduct(Product product, int quantity) {
        int currentQuantity = products.getOrDefault(product, 0);
        products.put(product, currentQuantity + quantity);
    }

    public double getTotalPrice() {
        double totalPrice = 0;
        for (Map.Entry<Product, Integer> entry : products.entrySet()) {
            totalPrice += entry.getKey().getPrice() * entry.getValue();
        }
        return totalPrice;
    }

    public int getProductCount() {
        int productCount = 0;
        for (int quantity : products.values()) {
            productCount += quantity;
        }
        return productCount;
    }
}
