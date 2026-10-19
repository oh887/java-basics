package org.example;

public class Person {
    String firstName = "Nikolay";
    String lastName = "Baskov";
    String age = "25";

    public static void main(String[] args) {
        Person person = new Person();
        person.introduce();
    }

    public void introduce() {
        System.out.println("Привет, меня зовут " + firstName + " " + lastName + "." + " Мне " + age + " лет");
    }
}
