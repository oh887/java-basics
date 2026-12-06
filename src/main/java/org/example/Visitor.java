package org.example;

public class Visitor {
    private static int totalVisitors = 0;

    public Visitor() {
        totalVisitors++;
    }

    public static int getTotalVisitors() {
        return totalVisitors;
    }

    public static void main(String[] args) {
        for (int i = 0; i < 5; i++) {
            new Visitor();
            System.out.println("Всего посетителей: " + Visitor.getTotalVisitors());
        }
    }
}
