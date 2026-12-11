package org.example;

public class CartMain {
    public static void main(String[] args) {
        Product bread = new Product("Хлеб", 45.50);
        Product milk = new Product("Молоко", 85.00);
        Product apple = new Product("Яблоко", 30.00);

        Cart cart = new Cart();
        cart.addProduct(bread, 2);
        cart.addProduct(milk, 1);
        cart.addProduct(apple, 3);
        cart.addProduct(new Product("Хлеб", 45.50), 1);

        System.out.println("Количество товаров: " + cart.getProductCount());
        System.out.printf("Общая сумма: %.2f%n", cart.getTotalPrice());
    }
}
