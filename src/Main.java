/**
 * Главный класс для работы с кодированием Хаффмана
 * @author Дмитрий Малышев
 * @since 2025
 */

import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Кодирование Хаффмана ===");
        System.out.println("1. Закодировать файл");
        System.out.println("2. Раскодировать файл");
        System.out.print("Выберите действие (1 или 2): ");

        int choice = scanner.nextInt();
        scanner.nextLine();

        if (choice == 1) {
            System.out.print("Введите путь к исходному файлу: ");
            String inputFile = scanner.nextLine();

            System.out.print("Введите путь для сохранения закодированного файла: ");
            String outputFile = scanner.nextLine();

            try {
                HuffmanEncoder.saveEncodedFile(inputFile, outputFile);
                System.out.println("Файл закодирован: " + inputFile + " -> " + outputFile);
            } catch (IOException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }

        } else if (choice == 2) {
            System.out.print("Введите путь к закодированному файлу: ");
            String inputFile = scanner.nextLine();

            System.out.print("Введите путь для сохранения раскодированного файла: ");
            String outputFile = scanner.nextLine();

            try {
                HuffmanDecoder.decodeFile(inputFile, outputFile);
                System.out.println("Файл раскодирован: " + inputFile + " -> " + outputFile);
            } catch (IOException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }

        } else {
            System.out.println("Неверный выбор");
        }

        scanner.close();
    }
}