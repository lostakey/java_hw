public class Main {
    public static void main(String[] args) {
        // Практика #1 - Примеры всех типов данных
        System.out.println("=== Практика #1 - Типы данных ===");

        // Целочисленные типы
        byte byteValue = 100;
        short shortValue = 30000;
        int intValue = 2000000000;
        long longValue = 9000000000000000000L;

        // Типы с плавающей точкой
        float floatValue = 3.14f;
        double doubleValue = 3.14159265359;

        // Символьный тип
        char charValue = 'A';

        // Булевский тип
        boolean booleanValue = true;

        // Нулевые значения по умолчанию
        byte defaultByte = 0;
        short defaultShort = 0;
        int defaultInt = 0;
        long defaultLong = 0L;
        float defaultFloat = 0.0f;
        double defaultDouble = 0.0;
        char defaultChar = '\u0000';
        boolean defaultBoolean = false;

        // Вывод значений
        System.out.println("byte: " + byteValue);
        System.out.println("short: " + shortValue);
        System.out.println("int: " + intValue);
        System.out.println("long: " + longValue);
        System.out.println("float: " + floatValue);
        System.out.println("double: " + doubleValue);
        System.out.println("char: " + charValue);
        System.out.println("boolean: " + booleanValue);

        // Практика #2 - Имя Дмитрий в Unicode
        System.out.println("\n=== Практика #2 - Имя Дмитрий в Unicode ===");

        char d = '\u0414';     // Д
        char m = '\u043C';     // м
        char i = '\u0438';     // и
        char t = '\u0442';     // т
        char r = '\u0440';     // р
        char i2 = '\u0438';    // и
        char y = '\u0439';     // й

        System.out.println("Моё имя: " + d + m + i + t + r + i2 + y);

        // Практика #3 - Область видимости переменных
        System.out.println("\n=== Практика #3 - Область видимости ===");

        int a = 1;
        {
            int b = 2;  // b объявлена внутри блока {}
        }
        // int c = a + b; // ОШИБКА КОМПИЛЯЦИИ!
        System.out.println("Переменная b недоступна вне блока {}");

        // Практика #4 - Перегруженный оператор + для String
        System.out.println("\n=== Практика #4 - Конкатенация строк ===");

        String name = "Дмитрий";
        int age = 20;
        double height = 1.75;
        boolean isStudent = true;

        // Конкатенация строк с различными типами
        String result = "Имя: " + name + ", Возраст: " + age +
                ", Рост: " + height + ", Студент: " + isStudent;

        System.out.println(result);

        // С базовыми типами
        String math = "Сумма: " + (5 + 3);     // "Сумма: 8"
        String numbers = "Числа: " + 10 + 20;  // "Числа: 1020"

        System.out.println(math);
        System.out.println(numbers);

        // Практика #5 - Арифметические операции с разными типами
        System.out.println("\n=== Практика #5 - Арифметика с разными типами ===");

        int intVal = 10;
        double doubleVal = 3.5;
        float floatVal = 2.5f;
        long longVal = 100L;

        // Результат - double (наибольший тип)
        double result1 = intVal + doubleVal;  // 10 + 3.5 = 13.5 (double)

        // Результат - float 
        float result2 = intVal + floatVal;    // 10 + 2.5 = 12.5 (float)

        // Результат - long
        long result3 = intVal + longVal;      // 10 + 100 = 110 (long)

        // Результат - double (float расширяется до double)
        double result4 = floatVal + doubleVal; // 2.5 + 3.5 = 6.0 (double)

        System.out.println("int + double = " + result1 + " (double)");
        System.out.println("int + float = " + result2 + " (float)");
        System.out.println("int + long = " + result3 + " (long)");
        System.out.println("float + double = " + result4 + " (double)");

        // Практика #6 - Сужающее преобразование типов
        System.out.println("\n=== Практика #6 - Сужающее преобразование ===");

        double doubleNum = 123.456;
        float floatNum = 45.67f;
        long longNum = 300L;
        int intNum = 200;

        // Сужающие преобразования с явным приведением
        int fromDouble = (int) doubleNum;    // 123 (дробная часть отбрасывается)
        int fromFloat = (int) floatNum;      // 45
        short fromLong = (short) longNum;    // 300
        byte fromInt = (byte) intNum;        // -56 (переполнение)

        System.out.println("(int) 123.456 = " + fromDouble);
        System.out.println("(int) 45.67f = " + fromFloat);
        System.out.println("(short) 300L = " + fromLong);
        System.out.println("(byte) 200 = " + fromInt);

        // Практика #7 - Преобразование типов в выражениях
        System.out.println("\n=== Практика #7 - Преобразование в выражениях ===");

        int aVal = 120;

        // byte b = aVal + 10; // ОШИБКА КОМПИЛЯЦИИ!
        // Результат aVal + 10 имеет тип int, требуется явное приведение

        byte c = (byte)(aVal + 10); // 130 (130 в пределах byte: -128 до 127)
        // byte d = aVal + 1; // ОШИБКА КОМПИЛЯЦИИ! Требуется приведение

        System.out.println("a = " + aVal);
        // System.out.println("b = ошибка компиляции");
        System.out.println("c = " + c); // 130
        // System.out.println("d = ошибка компиляции");

        // Правильный вариант:
        byte b = (byte)(aVal + 10);
        byte bb = (byte)(aVal + 1);
        System.out.println("b = " + b);
        System.out.println("d = " + d);

        // Практика #8 - Type inference с var
        System.out.println("\n=== Практика #8 - Type inference с var ===");

        // Type inference - компилятор сам определяет тип
        var userName = "Дмитрий";           // String
        var userAge = 25;                // int
        var userHeight = 1.75;           // double
        var userIsStudent = true;        // boolean
        var userNumbers = new int[]{1, 2, 3}; // int[]

        // Вывод типов
        System.out.println("userName: " + userName + " (тип: String)");
        System.out.println("userAge: " + userAge + " (тип: int)");
        System.out.println("userHeight: " + userHeight + " (тип: double)");
        System.out.println("userIsStudent: " + userIsStudent + " (тип: boolean)");
        System.out.println("userNumbers: массив длины " + userNumbers.length + " (тип: int[])");

        // var нельзя использовать без инициализации
        // var x; // ОШИБКА!

        // var нельзя использовать для null без явного указания
        // var y = null; // ОШИБКА!
        String z = null; // Правильно
    }
}