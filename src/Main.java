/**
 * Практическая работа по операторам в Java
 * Демонстрация всех типов операторов и их приоритета
 *
 * @author Дмитрий Малышев
 * @version 1.0
 * @since 2025
 */
public class Main {

    /**
     * Главный метод программы
     * @param args аргументы командной строки
     */
    public static void main(String[] args) {
        // Практика #1 - Все операторы
        demonstrateAllOperators();

        // Практика #2 - Оператор instanceof
        demonstrateInstanceofOperator();
    }

    /**
     * Демонстрация всех операторов Java с базовыми типами и String
     */
    private static void demonstrateAllOperators() {
        System.out.println("=== Практика #1 - Все операторы ===");

        // 1. Операторы присваивания =, +=, -=, *=, /=, %=
        System.out.println("\n--- Операторы присваивания ---");
        int a = 10;                     // Простое присваивание =
        System.out.println("a = 10: " + a);

        a += 5;                         // Сложение с присваиванием +=
        System.out.println("a += 5: " + a);

        a -= 3;                         // Вычитание с присваиванием -=
        System.out.println("a -= 3: " + a);

        a *= 2;                         // Умножение с присваиванием *=
        System.out.println("a *= 2: " + a);

        a /= 4;                         // Деление с присваиванием /=
        System.out.println("a /= 4: " + a);

        a %= 3;                         // Остаток от деления с присваиванием %=
        System.out.println("a %= 3: " + a);

        // Строковые операторы +=
        String text = "Hello";
        text += " World";               // Конкатенация строк с присваиванием
        System.out.println("text += \\\" World\\\": " + text);

        // 2. Тернарный оператор ?:
        System.out.println("\n--- Тернарный оператор ?: ---");
        int x = 10, y = 20;
        int max = (x > y) ? x : y;      // Тернарный оператор
        System.out.println("max = (x > y) ? x : y: " + max);

        // 3. Логические операторы ||, &&, |, ^, &
        System.out.println("\n--- Логические операторы ---");
        boolean b1 = true, b2 = false;
        System.out.println("true || false: " + (b1 || b2));  // Логическое ИЛИ
        System.out.println("true && false: " + (b1 && b2));  // Логическое И
        System.out.println("true | false: " + (b1 | b2));    // Побитовое ИЛИ
        System.out.println("true ^ false: " + (b1 ^ b2));    // Исключающее ИЛИ
        System.out.println("true & false: " + (b1 & b2));    // Побитовое И

        // 4. Операторы сравнения ==, !=, >, >=, <, <=
        System.out.println("\n--- Операторы сравнения ---");
        int num1 = 10, num2 = 20;
        System.out.println("10 == 20: " + (num1 == num2));   // Равно
        System.out.println("10 != 20: " + (num1 != num2));   // Не равно
        System.out.println("10 > 20: " + (num1 > num2));     // Больше
        System.out.println("10 >= 20: " + (num1 >= num2));   // Больше или равно
        System.out.println("10 < 20: " + (num1 < num2));     // Меньше
        System.out.println("10 <= 20: " + (num1 <= num2));   // Меньше или равно

        // Сравнение строк
        String s1 = "hello";
        String s2 = "world";
        System.out.println("\\\"hello\\\" == \\\"world\\\": " + (s1 == s2)); // Сравнение ссылок
        System.out.println("\\\"hello\\\".equals(\\\"world\\\"): " + s1.equals(s2)); // Сравнение содержимого

        // 5. Побитовые сдвиги >>, >>>, <<
        System.out.println("\n--- Побитовые сдвиги ---");
        int number = 16; // 10000 в двоичной
        System.out.println("16 >> 2: " + (number >> 2));     // Сдвиг вправо (4)
        System.out.println("16 >>> 2: " + (number >>> 2));   // Беззнаковый сдвиг вправо (4)
        System.out.println("16 << 2: " + (number << 2));     // Сдвиг влево (64)

        // 6. Арифметические операторы +, -, *, /, %
        System.out.println("\n--- Арифметические операторы ---");
        int p = 15, q = 4;
        System.out.println("15 + 4: " + (p + q));    // Сложение
        System.out.println("15 - 4: " + (p - q));    // Вычитание
        System.out.println("15 * 4: " + (p * q));    // Умножение
        System.out.println("15 / 4: " + (p / q));    // Деление (целочисленное)
        System.out.println("15 % 4: " + (p % q));    // Остаток от деления

        // Конкатенация строк
        String hello = "Hello" + " " + "World";
        System.out.println("Конкатенация: \\\"Hello\\\" + \\\" \\\" + \\\"World\\\": " + hello);

        // 7. Унарные операторы ++, --, ~, !
        System.out.println("\n--- Унарные операторы ---");
        int counter = 5;

        // Префиксная форма ++
        System.out.println("Исходное значение: " + counter);
        System.out.println("++counter: " + (++counter)); // Сначала увеличиваем, потом используем
        System.out.println("После ++counter: " + counter);

        // Постфиксная форма ++
        counter = 5; // Сбрасываем значение
        System.out.println("counter++: " + (counter++)); // Сначала используем, потом увеличиваем
        System.out.println("После counter++: " + counter);

        // Префиксная форма --
        counter = 5;
        System.out.println("--counter: " + (--counter)); // Сначала уменьшаем, потом используем

        // Постфиксная форма --
        counter = 5;
        System.out.println("counter--: " + (counter--)); // Сначала используем, потом уменьшаем
        System.out.println("После counter--: " + counter);

        // Побитовое НЕ ~
        byte byteVal = 5; // 00000101
        System.out.println("~5: " + (~byteVal)); // 11111010 (-6)

        // Логическое НЕ !
        boolean flag = true;
        System.out.println("!true: " + (!flag));

        // 8. Приоритет операторов
        System.out.println("\n--- Приоритет операторов ---");
        int result = 10 + 5 * 2; // 5*2=10, затем 10+10=20
        System.out.println("10 + 5 * 2 = " + result + " (умножение имеет высший приоритет)");

        result = (10 + 5) * 2; // 10+5=15, затем 15*2=30
        System.out.println("(10 + 5) * 2 = " + result + " (скобки меняют приоритет)");
    }

    /**
     * Демонстрация оператора instanceof
     * Показывает проверку типов объектов и работу с null
     */
    private static void demonstrateInstanceofOperator() {
        System.out.println("\n=== Практика #2 - Оператор instanceof ===");

        // Создаем объекты разных типов
        String text = "Hello";
        Integer number = 42;
        Object obj = new Object();

        // Проверка типов объектов
        System.out.println("text instanceof String: " + (text instanceof String));
        System.out.println("number instanceof Integer: " + (number instanceof Integer));
        System.out.println("number instanceof Number: " + (number instanceof Number));
        System.out.println("obj instanceof String: " + (obj instanceof String));

        // Наследование и instanceof
        Animal animal = new Animal();
        Dog dog = new Dog();
        Animal animalDog = new Dog(); // Полиморфизм

        System.out.println("animal instanceof Animal: " + (animal instanceof Animal));
        System.out.println("dog instanceof Dog: " + (dog instanceof Dog));
        System.out.println("dog instanceof Animal: " + (dog instanceof Animal));
        System.out.println("animalDog instanceof Animal: " + (animalDog instanceof Animal));
        System.out.println("animalDog instanceof Dog: " + (animalDog instanceof Dog));

        // Особый случай - null объект
        System.out.println("\n--- Работа с null ---");
        String nullString = null;

        // instanceof с null всегда возвращает false
        System.out.println("nullString instanceof String: " + (nullString instanceof String));

        // Проверка перед приведением типов (безопасное приведение)
        Object unknownObject = "Это строка";

        if (unknownObject instanceof String) {
            String safeString = (String) unknownObject;
            System.out.println("Безопасное приведение: " + safeString.toUpperCase());
        }

        if (unknownObject instanceof Integer) {
            Integer safeInteger = (Integer) unknownObject;
            System.out.println("Это число: " + safeInteger);
        } else {
            System.out.println("Объект не является Integer");
        }
    }
}

/**
 * Базовый класс для демонстрации наследования
 */
class Animal {
    // Базовый класс
}

/**
 * Производный класс для демонстрации наследования
 */
class Dog extends Animal {
    // Производный класс
}