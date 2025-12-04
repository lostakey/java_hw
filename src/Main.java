/**
 * Практическая работа по исключениям в Java
 * @author Дмитрий Малышев
 * @since 2025
 */

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Практика #1 - Классы исключений ===\n");

        System.out.println("Throwable - базовый класс для всех исключений и ошибок");
        System.out.println("Error - системные ошибки (не обрабатываются)");
        System.out.println("Exception - проверяемые исключения (требуют обработки)");
        System.out.println("RuntimeException - непроверяемые исключения (не требуют обработки)");

        System.out.println("\n=== Практика #2 - Примеры исключений ===\n");

        // 1. ArithmeticException - арифметическая ошибка
        System.out.println("1. ArithmeticException:");
        try {
            int result = 10 / 0; // Деление на ноль
        } catch (ArithmeticException e) {
            System.out.println("   Поймано: " + e.getClass().getSimpleName() + " - " + e.getMessage());
        }

        // 2. ArrayIndexOutOfBoundsException - выход за границы массива
        System.out.println("\n2. ArrayIndexOutOfBoundsException:");
        int[] array = {1, 2, 3};
        try {
            int value = array[5]; // Несуществующий индекс
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("   Поймано: " + e.getClass().getSimpleName() + " - " + e.getMessage());
        }

        // 3. IllegalArgumentException - недопустимый аргумент
        System.out.println("\n3. IllegalArgumentException:");
        try {
            setAge(-5); // Отрицательный возраст
        } catch (IllegalArgumentException e) {
            System.out.println("   Поймано: " + e.getClass().getSimpleName() + " - " + e.getMessage());
        }

        // 4. ClassCastException - недопустимое приведение типов
        System.out.println("\n4. ClassCastException:");
        Object obj = "Это строка";
        try {
            Integer number = (Integer) obj; // Неправильное приведение
        } catch (ClassCastException e) {
            System.out.println("   Поймано: " + e.getClass().getSimpleName() + " - " + e.getMessage());
        }

        // 5. NullPointerException - обращение к null
        System.out.println("\n5. NullPointerException:");
        String text = null;
        try {
            int length = text.length(); // Вызов метода у null
        } catch (NullPointerException e) {
            System.out.println("   Поймано: " + e.getClass().getSimpleName() + " - " + e.getMessage());
        }
    }

    private static void setAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Возраст не может быть отрицательным: " + age);
        }
        System.out.println("   Возраст установлен: " + age);
    }
}