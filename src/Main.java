/**
 * Практическая работа по форматированию информации в Java
 * @author Дмитрий Малышев
 * @since 2025
 */

import java.util.Formatter;
import java.util.Date;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Практика #1 - Пять спецификаторов формата ===\n");

        // Используем Formatter как в теории
        Formatter formatter = new Formatter();

        // 1. %s - строковое представление
        formatter.format("1. %%s: Имя: %s%n", "Мария");

        // 2. %d - десятичное целое
        formatter.format("2. %%d: Количество: %d%n", 15);

        // 3. %f - число с плавающей точкой
        formatter.format("3. %%f: Температура: %.1f°C%n", 23.567);

        // 4. %b - логическое значение
        formatter.format("4. %%b: Доступно: %b%n", true);

        // 5. %c - символьное представление
        formatter.format("5. %%c: Символ: %c%n", 'X');

        System.out.print(formatter.toString());
        formatter.close();

        System.out.println("\n=== Практика #2 - Метод flush() ===\n");

        System.out.println("Метод flush() принудительно записывает данные из буфера в поток вывода.");
        System.out.println("Используется для потоков (FileOutputStream, BufferedWriter и др.)");
        System.out.println("Гарантирует, что данные будут записаны немедленно.");

        System.out.println("\n=== Практика #3 - Пять спецификаторов времени и даты ===\n");

        Date current = new Date();
        Formatter timeFormatter = new Formatter();

        // 1. %tH - час (00-23)
        timeFormatter.format("1. %%tH: Час: %tH%n", current);

        // 2. %tM - минуты
        timeFormatter.format("2. %%tM: Минуты: %tM%n", current);

        // 3. %tS - секунды
        timeFormatter.format("3. %%tS: Секунды: %tS%n", current);

        // 4. %tY - год (4 цифры)
        timeFormatter.format("4. %%tY: Год: %tY%n", current);

        // 5. %tm - месяц (01-12)
        timeFormatter.format("5. %%tm: Месяц: %tm%n", current);

        System.out.print(timeFormatter.toString());
        timeFormatter.close();
    }
}