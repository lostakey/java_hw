/**
 * Практическая работа по StringBuilder и StringBuffer в Java
 * @author Дмитрий Малышев
 * @since 2025
 */

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Практика #1 - Методы StringBuilder и StringBuffer ===\n");

        // Создание объектов
        StringBuilder sb = new StringBuilder("Hello");
        StringBuffer sbf = new StringBuffer("Hello");

        // 1. append() - добавляет строку в конец
        sb.append(" World");
        sbf.append(" World");
        System.out.println("1. append(): " + sb.toString() + " (добавление в конец)");

        // 2. insert() - вставляет строку по индексу
        sb.insert(5, ",");
        sbf.insert(5, ",");
        System.out.println("2. insert(5,','): " + sb.toString() + " (вставка по индексу)");

        // 3. delete() - удаляет символы по диапазону
        sb.delete(5, 6);
        sbf.delete(5, 6);
        System.out.println("3. delete(5,6): " + sb.toString() + " (удаление диапазона)");

        // 4. deleteCharAt() - удаляет один символ
        sb.deleteCharAt(5);
        sbf.deleteCharAt(5);
        System.out.println("4. deleteCharAt(5): " + sb.toString() + " (удаление одного символа)");

        // 5. replace() - заменяет диапазон новой строкой
        sb.replace(5, 11, "Java");
        sbf.replace(5, 11, "Java");
        System.out.println("5. replace(): " + sb.toString() + " (замена диапазона)");

        // 6. reverse() - переворачивает строку
        sb.reverse();
        sbf.reverse();
        System.out.println("6. reverse(): " + sb.toString() + " (обратный порядок)");
        sb.reverse(); // Возвращаем обратно
        sbf.reverse();

        // 7. charAt() - возвращает символ по индексу
        System.out.println("7. charAt(0): '" + sb.charAt(0) + "' (символ по индексу)");

        // 8. setCharAt() - устанавливает символ по индексу
        sb.setCharAt(0, 'h');
        sbf.setCharAt(0, 'h');
        System.out.println("8. setCharAt(0,'h'): " + sb.toString() + " (установка символа)");

        // 9. length() - возвращает длину
        System.out.println("9. length(): " + sb.length() + " (текущая длина)");

        // 10. capacity() - возвращает емкость буфера
        System.out.println("10. capacity(): " + sb.capacity() + " (емкость буфера)");

        // Дополнительные методы
        sb.ensureCapacity(50); // Гарантирует минимальную емкость
        sb.trimToSize(); // Уменьшает емкость до текущей длины

        System.out.println("\n=== Практика #2 - Преобразование между классами ===\n");

        // 1. String → StringBuilder/StringBuffer
        String str = "Пример строки";
        StringBuilder sbFromStr = new StringBuilder(str);
        StringBuffer sbfFromStr = new StringBuffer(str);
        System.out.println("1. String → StringBuilder/StringBuffer:");
        System.out.println("   String: \"" + str + "\"");
        System.out.println("   StringBuilder: \"" + sbFromStr + "\"");
        System.out.println("   StringBuffer: \"" + sbfFromStr + "\"");

        // 2. StringBuilder/StringBuffer -> String
        StringBuilder sb2 = new StringBuilder("Hello Java");
        StringBuffer sbf2 = new StringBuffer("Hello Java");
        String strFromSb = sb2.toString();
        String strFromSbf = sbf2.toString();
        System.out.println("\n2. StringBuilder/StringBuffer -> String:");
        System.out.println("   StringBuilder.toString(): \"" + strFromSb + "\"");
        System.out.println("   StringBuffer.toString(): \"" + strFromSbf + "\"");

        // 3. StringBuilder <-> StringBuffer (через String)
        StringBuilder sb3 = new StringBuilder("Test");
        StringBuffer sbf3 = new StringBuffer("Test");

        // StringBuilder -> StringBuffer
        String tempStr = sb3.toString();
        StringBuffer sbfFromSb = new StringBuffer(tempStr);

        // StringBuffer -> StringBuilder
        String tempStr2 = sbf3.toString();
        StringBuilder sbFromSbf = new StringBuilder(tempStr2);

        System.out.println("\n3. Взаимные преобразования:");
        System.out.println("   StringBuilder -> String -> StringBuffer: \"" + sbfFromSb + "\"");
        System.out.println("   StringBuffer -> String -> StringBuilder: \"" + sbFromSbf + "\"");

        // 4. Другие способы String -> StringBuilder/StringBuffer
        String str2 = "Еще один пример";
        StringBuilder sb4 = new StringBuilder();
        sb4.append(str2); // Через append

        StringBuffer sbf4 = new StringBuffer();
        sbf4.append(str2);

        System.out.println("\n4. Через append():");
        System.out.println("   StringBuilder через append: \"" + sb4 + "\"");
        System.out.println("   StringBuffer через append: \"" + sbf4 + "\"");
    }
}