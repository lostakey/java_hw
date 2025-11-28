/**
 * Главный класс для демонстрации вызовов статического метода
 * @author Дмитрий Малышев
 * @since 2025
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Практика #1 - Варианты вызова статического метода ===\n");

        // Вариант 1: Вызов через имя класса
        System.out.println("--- Вызов через имя класса ---");
        A.printVars();

        // Вариант 2: Вызов через объект класса
        System.out.println("\n--- Вызов через объект класса ---");
        A obj = new A();
        obj.printVars();

        // Вариант 3: Вызов из другого статического метода того же класса
        System.out.println("\n--- Вызов из другого статического метода того же класса ---");
        callPrintVarsFromSameClass();

        // Вариант 4: Вызов из статического метода другого класса
        System.out.println("\n--- Вызов из статического метода другого класса ---");
        callPrintVarsFromDifferentClass();
    }

    // Статический метод для демонстрации вызова из того же класса
    public static void callPrintVarsFromSameClass() {
        A.printVars(); // Вызов через имя класса
    }

    // Статический метод для демонстрации вызова из другого класса
    public static void callPrintVarsFromDifferentClass() {
        A.printVars(); // Вызов через имя класса
    }
}