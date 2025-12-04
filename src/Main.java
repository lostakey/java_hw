/**
 * Практическая работа по переопределению методов и полиморфизму в Java
 * @author Дмитрий Малышев
 * @since 2025
 */

/**
 * Практика #1 - Перегруженные методы (overloading)
 */
class Calculator {
    // Перегрузка метода add()
    public int add(int a, int b) {
        System.out.print("add(int, int): ");
        return a + b;
    }

    public int add(int a, int b, int c) {
        System.out.print("add(int, int, int): ");
        return a + b + c;
    }

    public double add(double a, double b) {
        System.out.print("add(double, double): ");
        return a + b;
    }

    public String add(String a, String b) {
        System.out.print("add(String, String): ");
        return a + b;
    }
}

/**
 * Практика #2 - Переопределенный метод (overriding)
 */
class Animal {
    public String makeSound() {
        return "Животное издает звук";
    }

    public Animal getInstance() {
        return new Animal();
    }
}

class Dog extends Animal {
    // Переопределение метода
    @Override
    public String makeSound() {
        return "Собака гавкает";
    }

    // Ошибка: несовпадение типа возвращаемого значения
    // @Override
    // public Dog getInstance() { // Должно быть Animal или его подтип
    //     return new Dog();
    // }
}

/**
 * Практика #3 - Аннотация @Override для обнаружения ошибок
 */
class Parent {
    public void showMessage() {
        System.out.println("Сообщение из Parent");
    }

    public void display(int value) {
        System.out.println("Display: " + value);
    }
}

class Child extends Parent {
    // Правильное переопределение
    @Override
    public void showMessage() {
        System.out.println("Сообщение из Child");
    }

    // Ошибка обнаружена благодаря @Override
    // @Override
    // public void showmessage() { // Опечатка в имени метода
    //     System.out.println("Ошибка: метод не найден в родителе");
    // }

    // @Override
    // public void display(String value) { // Несовпадение параметров
    //     System.out.println("Ошибка: разные параметры");
    // }
}

/**
 * Главный класс для демонстрации практики
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Практика #1 - Перегруженные методы ===");
        Calculator calc = new Calculator();
        System.out.println(calc.add(5, 3));
        System.out.println(calc.add(1, 2, 3));
        System.out.println(calc.add(2.5, 3.5));
        System.out.println(calc.add("Hello", " World"));

        System.out.println("\n=== Практика #2 - Переопределенные методы ===");
        Animal animal = new Animal();
        Dog dog = new Dog();
        System.out.println("Animal: " + animal.makeSound());
        System.out.println("Dog: " + dog.makeSound());

        // Полиморфизм
        Animal polymorphicDog = new Dog();
        System.out.println("Полиморфизм: " + polymorphicDog.makeSound());

        System.out.println("\n=== Практика #3 - Аннотация @Override ===");
        Child child = new Child();
        child.showMessage();
        child.display(10);
    }
}