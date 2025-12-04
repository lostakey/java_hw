/**
 * Практическая работа по потокам ввода/вывода в Java
 * @author Дмитрий Малышев
 * @since 2025
 */

import java.io.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Практика #1 - InputStream.read() ===\n");

        // Пример использования ByteArrayInputStream (подкласс InputStream)
        byte[] data = {65, 66, 67, 68, 69}; // ASCII: A, B, C, D, E
        try (InputStream input = new ByteArrayInputStream(data)) {
            int byteValue;
            System.out.print("Прочитанные байты: ");
            while ((byteValue = input.read()) != -1) {
                System.out.print(byteValue + "(" + (char)byteValue + ") ");
            }
            System.out.println();
        } catch (IOException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        System.out.println("\n=== Практика #2 - OutputStream.write(int) ===\n");

        // Пример использования ByteArrayOutputStream (подкласс OutputStream)
        try (OutputStream output = new ByteArrayOutputStream()) {
            output.write(72);  // H
            output.write(101); // e
            output.write(108); // l
            output.write(108); // l
            output.write(111); // o

            ByteArrayOutputStream baos = (ByteArrayOutputStream) output;
            System.out.println("Записанные данные: " + baos.toString());
        } catch (IOException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        System.out.println("\n=== Практика #3 - Зачем Reader/Writer? ===\n");

        System.out.println("Reader/Writer работают с символами (char), а InputStream/OutputStream с байтами.");
        System.out.println("Reader/Writer автоматически обрабатывают кодировки символов.");
        System.out.println("InputStream/OutputStream для бинарных данных, Reader/Writer для текста.");

        System.out.println("\n=== Практика #4 - AutoCloseable ===\n");

        System.out.println("AutoCloseable нужен для автоматического закрытия ресурсов в try-with-resources.");
        System.out.println("Пример с FileInputStream (реализует AutoCloseable):");

        // Пример try-with-resources
        try (InputStream fileInput = new ByteArrayInputStream("Тест".getBytes())) {
            System.out.println("Ресурс открыт, читаем данные...");
            int dataByte = fileInput.read();
            System.out.println("Первый байт: " + dataByte);
        } catch (IOException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        // Ресурс автоматически закрывается здесь
    }
}