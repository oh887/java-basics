package org.example;

import java.util.List;
import java.util.Locale;

public class BudgetPurchase {
    public static void main(String[] args) {
        BudgetPurchase budgetPurchase = new BudgetPurchase();
        budgetPurchase.calculateFruitPrices();
    }

    public void calculateFruitPrices() {
        List<Double> prices = List.of(100.86, 58.45, 399.89, 265.48, 650.32);
        double budget = 1000;
        double total = 0;
        int count = 0;

        while (count < prices.size() && total + prices.get(count) <= budget) {
            total += prices.get(count);
            count++;
        }

        System.out.printf(Locale.US, "Куплено: %d шт. на сумму %.2f%n", count, total);
        System.out.printf(Locale.US, "Остаток бюджета: %.2f%n", budget - total);
        System.out.println("Не куплено: " + (prices.size() - count) + " шт.");
    }
}
