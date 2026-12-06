package org.example;

public class Person {
    private String firstName;
    private String lastName;
    private int age;

    public Person(String firstName, String lastName, int age) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
    }

    public static void main(String[] args) {
        // Раньше: сначала создавали объект, затем заполняли каждое поле.
        // Person person = new Person();
        // person.firstName = "Nikolay";
        // person.lastName = "Baskov";
        // person.age = 25;
        // person.introduce();

        Person firstPerson = new Person("Nikolay", "Baskov", 25);
        Person secondPerson = new Person("Anna", "Ivanova", 28);
        Person thirdPerson = new Person("Maxim", "Petrov", 32);

        firstPerson.introduce();
        secondPerson.introduce();
        thirdPerson.introduce();
    }

    public void introduce() {
        System.out.println("Привет, меня зовут " + firstName + " " + lastName + "." + " Мне " + age + " лет");
    }
}
