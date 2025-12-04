/**
 * Практическая работа по классу String в Java
 * @author Дмитрий Малышев
 * @since 2025
 */

import java.util.StringJoiner;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Практика #1 - Методы класса String ===\n");

        String str1 = "Hello, World!";
        String str2 = "Java Programming";
        String str3 = "   Hello World   ";
        String str4 = "apple,banana,orange";

        // 1. length() - возвращает длину строки
        System.out.println("1. length(): " + str1.length() + " (длина строки)");

        // 2. charAt() - возвращает символ по индексу
        System.out.println("2. charAt(0): '" + str1.charAt(0) + "' (символ по индексу)");

        // 3. substring() - возвращает подстроку
        System.out.println("3. substring(0,5): \"" + str1.substring(0, 5) + "\" (подстрока)");

        // 4. toLowerCase() и toUpperCase() - изменение регистра
        System.out.println("4. toLowerCase(): \"" + str1.toLowerCase() + "\" (нижний регистр)");
        System.out.println("   toUpperCase(): \"" + str1.toUpperCase() + "\" (верхний регистр)");

        // 5. trim() - удаляет пробелы в начале и конце
        System.out.println("5. trim(): \"" + str3.trim() + "\" (без пробелов по краям)");

        // 6. replace() - заменяет символы
        System.out.println("6. replace('o','0'): \"" + str1.replace('o', '0') + "\" (замена символов)");

        // 7. split() - разделяет строку на массив
        String[] fruits = str4.split(",");
        System.out.println("7. split(','): [" + String.join(", ", fruits) + "] (разделение строки)");

        // 8. contains() - проверяет наличие подстроки
        System.out.println("8. contains(\"World\"): " + str1.contains("World") + " (проверка наличия)");

        // 9. startsWith() и endsWith() - проверка начала/конца
        System.out.println("9. startsWith(\"Hello\"): " + str1.startsWith("Hello") + " (начинается с)");
        System.out.println("   endsWith(\"!\"): " + str1.endsWith("!") + " (заканчивается на)");

        // 10. equals() и equalsIgnoreCase() - сравнение строк
        System.out.println("10. equals(\"hello, world!\"): " + str1.equals("hello, world!") + " (точное сравнение)");
        System.out.println("    equalsIgnoreCase(\"hello, world!\"): " + str1.equalsIgnoreCase("hello, world!") + " (без учета регистра)");

        System.out.println("\n=== Практика #2 - StringJoiner ===\n");

        // Пример 1: Простой StringJoiner
        StringJoiner joiner1 = new StringJoiner(", ");
        joiner1.add("Яблоко");
        joiner1.add("Банан");
        joiner1.add("Апельсин");
        System.out.println("Пример 1: " + joiner1.toString());

        // Пример 2: StringJoiner с префиксом и суффиксом
        StringJoiner joiner2 = new StringJoiner(" | ", "[", "]");
        joiner2.add("Java");
        joiner2.add("Python");
        joiner2.add("C++");
        System.out.println("Пример 2: " + joiner2.toString());

        // Пример 3: Объединение StringJoiner
        StringJoiner joiner3 = new StringJoiner(", ", "{", "}");
        joiner3.add("один").add("два").add("три");
        System.out.println("Пример 3: " + joiner3.toString());

        System.out.println("\n=== Практика #3 - Тройные кавычки ===\n");

        /*
         * Ответ на Практику #3:
         * Тройные кавычки (""") появились в Java 15 как текстовые блоки.
         * Они нужны для удобного написания многострочных строк без экранирования.
         */

        // Пример с обычной строкой (неудобно)
        String oldStyle = "public class Main {\n" +
                "    public static void main(String[] args) {\n" +
                "        System.out.println(\"Hello\");\n" +
                "    }\n" +
                "}";

        // Пример с текстовыми блоками (Java 15+)
        String textBlock = """
            public class Main {
                public static void main(String[] args) {
                    System.out.println("Hello");
                }
            }
            """;

        System.out.println("Пример текстового блока:\n" + textBlock);
        System.out.println("Текстовые блоки сохраняют форматирование и упрощают");
        System.out.println("написание многострочного текста (JSON, HTML, SQL, код).");
    }
}