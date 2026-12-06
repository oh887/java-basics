package org.example;

public final class MathHelper {
    private MathHelper() {
    }

    public static int sum(int a, int b) {
        return a + b;
    }

    public static int max(int a, int b) {
        return Math.max(a, b);
    }

    public static boolean isEven(int number) {
        return number % 2 == 0;
    }

    public static void main(String[] args) {
        System.out.println("Сумма: " + MathHelper.sum(10, 5));
        System.out.println("Максимум: " + MathHelper.max(10, 5));
        System.out.println("Число 10 чётное: " + MathHelper.isEven(10));
    }
}
