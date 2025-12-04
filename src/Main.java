/**
 * Практическая работа по классу Scanner в Java
 * @author Дмитрий Малышев
 * @since 2025
 */

import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Практика #1 - Чтение из файла с помощью Scanner ===\n");

        // Создаем временный файл с данными
        String fileName = "test_data.txt";
        createTestFile(fileName);

        // Чтение данных из файла с помощью Scanner
        try (Scanner fileScanner = new Scanner(new File(fileName))) {
            System.out.println("Содержимое файла:");

            // Чтение строки целиком
            if (fileScanner.hasNextLine()) {
                String header = fileScanner.nextLine();
                System.out.println("Заголовок: " + header);
            }

            System.out.println("\nДанные:");
            // Чтение по частям
            while (fileScanner.hasNext()) {
                if (fileScanner.hasNextInt()) {
                    int number = fileScanner.nextInt();
                    System.out.println("Число: " + number);
                } else if (fileScanner.hasNextDouble()) {
                    double decimal = fileScanner.nextDouble();
                    System.out.println("Десятичное: " + decimal);
                } else {
                    String text = fileScanner.next();
                    System.out.println("Текст: " + text);
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("Файл не найден: " + e.getMessage());
        }

        // Удаляем временный файл
        new File(fileName).delete();
    }

    private static void createTestFile(String fileName) {
        try (java.io.PrintWriter writer = new java.io.PrintWriter(fileName)) {
            writer.println("Тестовые данные");
            writer.println("100 200 300");
            writer.println("12.5 45.67 89.01");
            writer.println("Java Scanner File");
        } catch (FileNotFoundException e) {
            System.out.println("Ошибка создания файла: " + e.getMessage());
        }
    }
}