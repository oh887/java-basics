package org.example;

import java.util.List;

public class FruitsList {
    public static void main(String[] args) {
        FruitsList fruitsList = new FruitsList();
        fruitsList.printFruits();
    }

    public void printFruits() {
        List<String> fruits = List.of("Банан", "Груша", "Виноград", "Слива", "Яблоко");
        for (int i = 0; i < fruits.size(); i++) {
            System.out.println((i + 1) + ". " + fruits.get(i));
        }
    }
}
