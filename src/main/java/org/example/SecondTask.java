package org.example;

import java.util.List;

public class SecondTask {
    public static void main(String[] args) {
        SecondTask secondTask = new SecondTask();
        secondTask.checkFruits();
    }

    public void checkFruits() {
        List<String> fruits = List.of("Банан", "Груша", "Виноград", "Слива", "Яблоко");
        for (int i = 0; i < fruits.size(); i++) {
            System.out.println((i + 1) + ". " + fruits.get(i));
        }
    }
}
