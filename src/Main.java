/**
 * Практическая работа по блоку finally в Java
 * @author Дмитрий Малышев
 * @since 2025
 */

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Практика #1 ===\n");
        System.out.println("try без catch и finally - НЕЛЬЗЯ.");
        System.out.println("Ошибка компиляции: try без catch или finally.");

        // Ошибка компиляции:
        // try {
        //     System.out.println("Код");
        // }

        System.out.println("\n=== Практика #2 ===\n");
        System.out.println("try только с finally - МОЖНО.");

        try {
            System.out.println("Код в try-блоке");
        } finally {
            System.out.println("Код в finally выполнится всегда");
        }

        System.out.println("\n=== Практика #3 ===\n");
        System.out.println("try с двумя finally - НЕЛЬЗЯ.");
        System.out.println("Ошибка компиляции: только один finally блок.");

        // Ошибка компиляции:
        // try {
        //     System.out.println("Код");
        // } finally {
        //     System.out.println("Первый finally");
        // } finally {
        //     System.out.println("Второй finally");
        // }
    }
}