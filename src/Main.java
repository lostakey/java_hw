/**
 * Практическая работа по вложенным (nested) классам в Java
 * @author Дмитрий Малышев
 * @since 2025
 */

/**
 * Практика #1 - Вложенный класс в интерфейсе
 */
interface Calculator {
    // Константа в интерфейсе
    String VERSION = "1.0";

    // Абстрактный метод интерфейса
    int calculate(int a, int b);

    // Статический метод интерфейса (Java 8+)
    static void printVersion() {
        System.out.println("Calculator version: " + VERSION);
    }

    // Вложенный класс в интерфейсе
    class DefaultCalculator implements Calculator {
        @Override
        public int calculate(int a, int b) {
            return a + b; // Реализация по умолчанию
        }

        // Дополнительный метод вложенного класса
        public void showInfo() {
            System.out.println("Это реализация по умолчанию");
        }
    }

    // Еще один вложенный класс - утилитарный
    class Utils {
        public static int multiply(int a, int b) {
            return a * b;
        }

        public static boolean isEven(int number) {
            return number % 2 == 0;
        }
    }
}

/**
 * Главный класс для демонстрации практики
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Практика #1 - Вложенный класс в интерфейсе ===\n");

        // Способ 1: Создание объекта вложенного класса напрямую
        System.out.println("--- Способ 1: Прямое создание ---");
        Calculator.DefaultCalculator defaultCalc = new Calculator.DefaultCalculator();
        int result = defaultCalc.calculate(5, 3);
        System.out.println("5 + 3 = " + result);
        defaultCalc.showInfo();

        // Способ 2: Использование через переменную интерфейса
        System.out.println("\n--- Способ 2: Через переменную интерфейса ---");
        Calculator calc = new Calculator.DefaultCalculator();
        result = calc.calculate(10, 20);
        System.out.println("10 + 20 = " + result);

        // Способ 3: Использование статических методов утилитарного класса
        System.out.println("\n--- Способ 3: Утилитарный класс ---");
        int product = Calculator.Utils.multiply(4, 5);
        System.out.println("4 * 5 = " + product);
        System.out.println("8 четное? " + Calculator.Utils.isEven(8));

        // Вызов статического метода интерфейса
        Calculator.printVersion();
    }
}