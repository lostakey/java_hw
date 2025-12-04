/**
 * Практическая работа по обработке нескольких исключений в Java
 * @author Дмитрий Малышев
 * @since 2025
 */

// Иерархия исключений для практики #1
class Ex1 extends Exception {
    public Ex1(String message) {
        super(message);
    }
}

class Ex2 extends Ex1 {
    public Ex2(String message) {
        super(message);
    }
}

class Ex3 extends Ex2 {
    public Ex3(String message) {
        super(message);
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Практика #1 ===\n");

        // 1. Несколько исключений обрабатываются одинаково
        System.out.println("1. Одинаковая обработка нескольких исключений:");
        try {
            int[] arr = new int[3];
            arr[5] = 10; // ArrayIndexOutOfBoundsException
        } catch (ArrayIndexOutOfBoundsException | NullPointerException e) {
            System.out.println("   Ошибка: " + e.getClass().getSimpleName());
        }

        // 2. Иерархия исключений (Ex1 -> Ex2 -> Ex3)
        System.out.println("\n2. Иерархия исключений:");
        try {
            throw new Ex3("Исключение Ex3");
        } catch (Ex3 e) {
            System.out.println("   Перехвачено Ex3");
        } catch (Ex2 e) {
            System.out.println("   Перехвачено Ex2");
        } catch (Ex1 e) {
            System.out.println("   Перехвачено Ex1");
        }

        System.out.println("\n=== Практика #2 ===\n");

        System.out.println("final в catch означает, что переменная исключения");
        System.out.println("не может быть переприсвоена внутри блока catch.");
    }
}