package org.example;

import java.util.List;
import java.util.Locale;

public class BudgetCheck {
    public static void main(String[] args) {
        BudgetCheck budgetCheck = new BudgetCheck();
        budgetCheck.checkSumPrice();
    }

    public void checkSumPrice() {
        List<Double> fruitPrices = List.of(100.86, 58.45, 399.89, 265.48, 650.32);
        double budget = 2000;
        double totalPrice = 0;
        for (double price : fruitPrices) {
            totalPrice += price;
        }

        System.out.printf(Locale.US, "Общая стоимость фруктов: %.2f рублей%n", totalPrice);

        if (totalPrice <= budget) {
            System.out.printf(Locale.US, "Бюджета хватает! Остаток: %.2f рублей%n", budget - totalPrice);
        } else {
            System.out.printf(Locale.US, "Бюджета не хватает! Вам не хватило %.2f рублей%n", totalPrice - budget);
        }
    }
}
