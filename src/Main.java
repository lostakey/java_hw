/**
 * Практическая работа по обработке исключений в Java
 * @author Дмитрий Малышев
 * @since 2025
 */

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Практика #1 - Обработка исключений ===\n");

        System.out.println("1. Исключение, которое будет перехвачено:");
        try {
            // Это исключение будет перехвачено
            int result = divide(10, 0);
        } catch (ArithmeticException e) {
            System.out.println("   Перехвачено: " + e.getClass().getSimpleName());
            System.out.println("   Сообщение: " + e.getMessage());
        }

        System.out.println("\n2. Исключение, которое приведет к аварийной остановке:");
        // Это исключение не будет перехвачено - аварийная остановка
        processArray();

        // Этот код не выполнится из-за аварийной остановки выше
        System.out.println("Этот текст не будет выведен");
    }

    // Метод, который может сгенерировать перехватываемое исключение
    private static int divide(int a, int b) {
        return a / b; // ArithmeticException при b = 0
    }

    // Метод, который сгенерирует неперехваченное исключение
    private static void processArray() {
        int[] numbers = {1, 2, 3};
        // ArrayIndexOutOfBoundsException - не будет перехвачено
        System.out.println("   Элемент массива: " + numbers[10]);
    }
}