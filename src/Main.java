/**
 * Практическая работа по циклам в Java
 * @author Дмитрий Малышев
 * @since 2025
 */
public class Main {
    public static void main(String[] args) {
        // Практика #1 - Бесконечные циклы
        demonstrateInfiniteLoops();

        // Практика #2 - Break и continue
        demonstrateBreakContinue();

    }

    /**
     * Практика #1 - Бесконечные циклы
     */
    private static void demonstrateInfiniteLoops() {
        System.out.println("=== Практика #1 - Бесконечные циклы ===");

        // Бесконечный while
        // while (true) {
        //     System.out.println("Бесконечный while");
        // }

        // Бесконечный do-while
        // do {
        //     System.out.println("Бесконечный do-while");
        // } while (true);

        // Бесконечный for
        // for (;;) {
        //     System.out.println("Бесконечный for");
        // }

        System.out.println("Бесконечные циклы закомментированы");
    }

    /**
     * Практика #2 - Break и continue
     */
    private static void demonstrateBreakContinue() {
        System.out.println("\n=== Практика #2 - Break и continue ===");

        // Break - выход из цикла
        System.out.println("Break пример:");
        for (int i = 1; i <= 10; i++) {
            if (i == 5) {
                break; // Выход при i = 5
            }
            System.out.print(i + " ");
        }

        // Continue - пропуск итерации
        System.out.println("\nContinue пример:");
        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0) {
                continue; // Пропуск четных чисел
            }
            System.out.print(i + " ");
        }

        // Break с меткой
        System.out.println("\nBreak с меткой:");
        outer: for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                if (i * j > 4) {
                    break outer; // Выход из обоих циклов
                }
                System.out.println(i + " * " + j + " = " + (i * j));
            }
        }
    }
}