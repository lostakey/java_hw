/**
 * Практическая работа по оператору выбора switch
 * @author Дмитрий Малышев
 * @since 2025
 */
public class Main {
    public static void main(String[] args) {
        // Практика #1 - Типы в switch
        demonstrateSwitchTypes();

        // Практика #2 - Отсутствие break
        demonstrateMissingBreak();
    }

    /**
     * Практика #1 - Демонстрация типов в switch
     */
    private static void demonstrateSwitchTypes() {
        System.out.println("=== Практика #1 - Типы в switch ===");

        // 1. int и Integer
        int intValue = 2;
        switch(intValue) {
            case 1: System.out.println("int case 1"); break;
            case 2: System.out.println("int case 2"); break;
            default: System.out.println("int default"); break;
        }

        // 2. byte и Byte
        byte byteValue = 10;
        switch(byteValue) {
            case 10: System.out.println("byte case 10"); break;
            case 20: System.out.println("byte case 20"); break;
        }

        // 3. short и Short
        short shortValue = 100;
        switch(shortValue) {
            case 100: System.out.println("short case 100"); break;
            case 200: System.out.println("short case 200"); break;
        }

        // 4. char и Character
        char charValue = 'A';
        switch(charValue) {
            case 'A': System.out.println("char case A"); break;
            case 'B': System.out.println("char case B"); break;
        }

        // 5. String (с Java 7)
        String stringValue = "hello";
        switch(stringValue) {
            case "hello": System.out.println("String case hello"); break;
            case "world": System.out.println("String case world"); break;
        }

        // 6. enum
        Color color = Color.RED;
        switch(color) {
            case RED: System.out.println("enum case RED"); break;
            case GREEN: System.out.println("enum case GREEN"); break;
        }
    }

    /**
     * Практика #2 - Демонстрация отсутствия break
     */
    private static void demonstrateMissingBreak() {
        System.out.println("\n=== Практика #2 - Отсутствие break ===");

        int value = 2;
        int i = 0;

        switch(value) {
            case 1:
                i = 1;
                break;
            case 2:
                i = 2;  // Нет break - выполнение переходит к следующему case
            case 3:
                i = 3;  // Этот код выполнится даже для value = 2
                break;
        }

        System.out.println("При value = 2, i = " + i + " (потому что нет break после case 2)");

        // Демонстрация "проваливания" через case
        System.out.println("\nДемонстрация проваливания:");
        for (int val = 1; val <= 4; val++) {
            System.out.print("value = " + val + " -> ");
            switch(val) {
                case 1: System.out.print("case1 ");
                case 2: System.out.print("case2 ");
                case 3: System.out.print("case3 "); break;
                default: System.out.print("default");
            }
            System.out.println();
        }
    }

    // enum для демонстрации
    enum Color {
        RED, GREEN, BLUE
    }
}