/**
 * Практическая работа по default и static методам в интерфейсах
 * @author Дмитрий Малышев
 * @since 2025
 */

/*
 * Практика #1:
 * Пример интерфейса с default и static методами
 */
interface Printer {
    // Абстрактный метод
    void print(String text);

    // default метод (неабстрактный)
    default void printDefault() {
        System.out.println("Default метод интерфейса Printer");
    }

    // static метод
    static void printStatic() {
        System.out.println("Static метод интерфейса Printer");
    }
}

/*
 * Класс, реализующий интерфейс Printer
 */
class ConsolePrinter implements Printer {
    @Override
    public void print(String text) {
        System.out.println("Печать: " + text);
    }

    // Можно переопределить default метод
    @Override
    public void printDefault() {
        System.out.println("Переопределенный default метод в ConsolePrinter");
    }
}

/*
 * Практика #2:
 * Ситуация с двумя интерфейсами с одинаковыми default методами
 */
interface InterfaceA {
    default void show() {
        System.out.println("Default метод из InterfaceA");
    }
}

interface InterfaceB {
    default void show() {
        System.out.println("Default метод из InterfaceB");
    }
}

/*
 * Класс, реализующий оба интерфейса
 * Решение конфликта:
 * 1. Переопределить конфликтующий метод
 * 2. Выбрать конкретную реализацию через super
 */
class ConflictClass implements InterfaceA, InterfaceB {
    // Обязательно переопределяем конфликтующий метод
    @Override
    public void show() {
        // Вариант 1: Выбрать реализацию InterfaceA
        InterfaceA.super.show();

        // Вариант 2: Выбрать реализацию InterfaceB
        // InterfaceB.super.show();

        // Вариант 3: Своя реализация
        System.out.println("Собственная реализация в ConflictClass");
    }
}

/**
 * Главный класс для демонстрации
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Практика #1 - Default и static методы ===");

        // Способ 1: Вызов через объект класса
        Printer printer = new ConsolePrinter();
        printer.print("Текст для печати");
        printer.printDefault(); // Вызов default метода

        // Способ 2: Вызов static метода через интерфейс
        Printer.printStatic(); // Только через имя интерфейса

        // Способ 3: Нельзя вызвать static метод через объект
        // printer.printStatic(); // Ошибка компиляции

        System.out.println("\n=== Практика #2 - Конфликт default методов ===");

        ConflictClass conflict = new ConflictClass();
        conflict.show();

        /*
         * Ответ на Практику #2:
         * Если класс реализует два интерфейса с одинаковыми default методами,
         * возникает конфликт компиляции. Компилятор требует явного разрешения конфликта.
         *
         * Способы решения:
         * 1. Переопределить метод в классе со своей реализацией
         * 2. Выбрать конкретную реализацию через InterfaceName.super.methodName()
         * 3. Сделать интерфейс абстрактным (убрать default)
         *
         * Класс ДОЛЖЕН переопределить конфликтующий метод.
         */
    }
}