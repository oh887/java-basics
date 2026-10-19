package org.example;

import java.util.List;

public class ThirdTask {
    public static void main(String[] args) {
        ThirdTask thirdTask = new ThirdTask();
        thirdTask.checkSumPrice();
    }

    public void checkSumPrice() {
        List<Double> fruitPrices = List.of(100.86, 58.45, 399.89, 265.48, 650.32);
        double budget = 2000;
        double totalPrice = 0;
        for (double price : fruitPrices) {
            totalPrice += price;
        }

        if (totalPrice <= budget) {
            System.out.printf("Бюджета хватает! Общая стоимость фруктов составляет: %.2f рублей%n", totalPrice);
        } else {
            System.out.printf("Бюджета не хватает! Вам не хватило %.2f рублей%n", totalPrice - budget);
        }
    }
}
