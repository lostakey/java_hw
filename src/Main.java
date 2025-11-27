/**
 * Практическая работа по классам-оболочкам в Java
 * Демонстрация работы с wrapper classes, автоупаковкой и кэшированием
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
        // Практика #1 - Метод decode()
        demonstrateDecodeMethod();

        // Практика #2 - Создание Boolean
        demonstrateBooleanCreation();

        // Практика #3 - NullPointerException при автоупаковке
        demonstrateNullPointerException();

        // Практика #4 - Кэширование Integer
        demonstrateIntegerCaching();
    }

    /**
     * Демонстрация использования метода decode() для различных систем счисления
     */
    private static void demonstrateDecodeMethod() {
        System.out.println("=== Практика #1 - Метод decode() ===");

        // Декодирование из разных систем счисления
        Integer decimal = Integer.decode("123");     // Десятичная система
        Integer octal = Integer.decode("0123");      // Восьмеричная система (0 в начале)
        Integer hex1 = Integer.decode("0x7B");       // Шестнадцатеричная (0x)
        Integer hex2 = Integer.decode("#7B");        // Шестнадцатеричная (#)

        System.out.println("Integer.decode(\"123\") = " + decimal);   // 123
        System.out.println("Integer.decode(\"0123\") = " + octal);    // 83 (8^2*1 + 8^1*2 + 8^0*3)
        System.out.println("Integer.decode(\"0x7B\") = " + hex1);     // 123 (7*16 + 11)
        System.out.println("Integer.decode(\"#7B\") = " + hex2);      // 123

        // Аналогично для других классов-оболочек
        Long longHex = Long.decode("0x7B");          // long из hex
        System.out.println("Long.decode(\"0x7B\") = " + longHex);
    }

    /**
     * Демонстрация всех способов создания экземпляра класса Boolean
     */
    private static void demonstrateBooleanCreation() {
        System.out.println("\n=== Практика #2 - Создание Boolean ===");

        // Способ 1: конструктор
        Boolean bool1 = new Boolean(true);           // Конструктор boolean
        Boolean bool2 = new Boolean("true");         // Конструктор String
        System.out.println("new Boolean(true): " + bool1);
        System.out.println("new Boolean(\"true\"): " + bool2);

        // Способ 2: valueOf() - предпочтительный способ
        Boolean bool3 = Boolean.valueOf(true);       // valueOf boolean
        Boolean bool4 = Boolean.valueOf("true");     // valueOf String
        Boolean bool5 = Boolean.valueOf("TRUE");     // valueOf String (регистр не важен)
        Boolean bool6 = Boolean.valueOf("false");    // valueOf String
        Boolean bool7 = Boolean.valueOf("anything"); // valueOf String (не true -> false)
        System.out.println("Boolean.valueOf(true): " + bool3);
        System.out.println("Boolean.valueOf(\"true\"): " + bool4);
        System.out.println("Boolean.valueOf(\"TRUE\"): " + bool5);
        System.out.println("Boolean.valueOf(\"false\"): " + bool6);
        System.out.println("Boolean.valueOf(\"anything\"): " + bool7);

        // Способ 3: parseBoolean() - возвращает примитив boolean
        boolean bool8 = Boolean.parseBoolean("true"); // parseBoolean String
        System.out.println("Boolean.parseBoolean(\"true\"): " + bool8);

        // Способ 4: автоупаковка
        Boolean bool9 = true;                        // Автоупаковка
        System.out.println("Автоупаковка Boolean bool9 = true: " + bool9);

        // Сравнение констант
        System.out.println("Boolean.TRUE: " + Boolean.TRUE);
        System.out.println("Boolean.FALSE: " + Boolean.FALSE);
    }

    /**
     * Демонстрация NullPointerException при автоупаковке/распаковке
     */
    private static void demonstrateNullPointerException() {
        System.out.println("\n=== Практика #3 - NullPointerException ===");

        // Создаем null Integer
        Integer nullInteger = null;

        try {
            // Попытка автораспаковки null объекта
            int primitiveInt = nullInteger; // NullPointerException!
            System.out.println("Этот код не выполнится: " + primitiveInt);
        } catch (NullPointerException e) {
            System.out.println("NullPointerException при автораспаковке: " + e.getMessage());
        }

        // Другие примеры, которые выбросят NPE
        Integer anotherNull = null;

        try {
            // Арифметические операции с null
            int result = anotherNull + 10; // NullPointerException
        } catch (NullPointerException e) {
            System.out.println("NullPointerException в арифметической операции: " + e.getMessage());
        }

        try {
            // Сравнение с примитивом
            boolean comparison = (anotherNull == 5); // NullPointerException
        } catch (NullPointerException e) {
            System.out.println("NullPointerException при сравнении: " + e.getMessage());
        }

        // Безопасная работа с null
        Integer safeInteger = null;
        if (safeInteger != null) {
            int safePrimitive = safeInteger; // Безопасная распаковка
            System.out.println("Безопасная распаковка: " + safePrimitive);
        } else {
            System.out.println("Объект null, распаковка не выполняется");
        }
    }

    /**
     * Демонстрация кэширования Integer и сравнения объектов
     */
    private static void demonstrateIntegerCaching() {
        System.out.println("\n=== Практика #4 - Кэширование Integer ===");

        // Значение за пределами кэша (-128 до 127)
        System.out.println("--- Значение 128 (вне кэша) ---");
        int i1 = 128;
        Integer a1 = i1; // Автоупаковка
        Integer b1 = i1; // Автоупаковка - создается новый объект

        System.out.println("a1==i1 " + (a1 == i1));         // true (автораспаковка)
        System.out.println("b1==i1 " + (b1 == i1));         // true (автораспаковка)
        System.out.println("a1==b1 " + (a1 == b1));         // false (разные объекты)
        System.out.println("a1.equals(i1) -> " + a1.equals(i1));     // true
        System.out.println("b1.equals(i1) -> " + b1.equals(i1));     // true
        System.out.println("a1.equals(b1) -> " + a1.equals(b1));     // true

        // Значение в пределах кэша (-128 до 127)
        System.out.println("\n--- Значение 127 (в кэше) ---");
        int i2 = 127;
        Integer a2 = i2; // Автоупаковка - используется кэшированный объект
        Integer b2 = i2; // Автоупаковка - используется тот же кэшированный объект

        System.out.println("a2==i2 " + (a2 == i2));         // true (автораспаковка)
        System.out.println("b2==i2 " + (b2 == i2));         // true (автораспаковка)
        System.out.println("a2==b2 " + (a2 == b2));         // true (один объект из кэша)
        System.out.println("a2.equals(i2) -> " + a2.equals(i2));     // true
        System.out.println("b2.equals(i2) -> " + b2.equals(i2));     // true
        System.out.println("a2.equals(b2) -> " + a2.equals(b2));     // true

        // Демонстрация IntegerCache
        System.out.println("\n--- Демонстрация IntegerCache ---");

        // Значения из кэша (-128 до 127) - один объект
        Integer c1 = 100;
        Integer c2 = 100;
        System.out.println("Integer 100 == Integer 100: " + (c1 == c2)); // true

        // Значения вне кэша - разные объекты
        Integer c3 = 200;
        Integer c4 = 200;
        System.out.println("Integer 200 == Integer 200: " + (c3 == c4)); // false

        // Явное создание объектов (всегда новые объекты)
        Integer c5 = new Integer(100);
        Integer c6 = new Integer(100);
        System.out.println("new Integer(100) == new Integer(100): " + (c5 == c6)); // false

        /*
         * Объяснение:
         * Класс IntegerCache кэширует объекты Integer для значений от -128 до 127.
         * При автоупаковке значений в этом диапазоне возвращаются кэшированные объекты.
         * Для значений вне этого диапазона создаются новые объекты.
         *
         * Оператор == сравнивает ссылки на объекты, а equals() сравнивает значения.
         * При сравнении Integer с int происходит автораспаковка Integer в int.
         */
    }
}