/**
 * Практическая работа по перечислениям в Java
 * @author Дмитрий Малышев
 * @since 2025
 */

/**
 * Практика #1 - Инициализация элементов перечисления
 */
enum CoffeeSize {
    // Инициализация элементов с параметрами
    SMALL(200, 50),
    MEDIUM(300, 75),
    LARGE(400, 100),
    XLARGE(500, 125);

    private final int volume;    // в мл
    private final int price;     // в рублях

    // Конструктор перечисления
    CoffeeSize(int volume, int price) {
        this.volume = volume;
        this.price = price;
    }

    public int getVolume() {
        return volume;
    }

    public int getPrice() {
        return price;
    }
}

/**
 * Практика #2 - Перечисление с дополнительным методом
 */
enum Day {
    MONDAY("Понедельник", false),
    TUESDAY("Вторник", false),
    WEDNESDAY("Среда", false),
    THURSDAY("Четверг", false),
    FRIDAY("Пятница", false),
    SATURDAY("Суббота", true),
    SUNDAY("Воскресенье", true);

    private final String russianName;
    private final boolean isWeekend;

    // Конструктор
    Day(String russianName, boolean isWeekend) {
        this.russianName = russianName;
        this.isWeekend = isWeekend;
    }

    // Дополнительный метод
    public String getDescription() {
        return russianName + (isWeekend ? " - выходной день" : " - рабочий день");
    }
}

/**
 * Главный класс для демонстрации практики
 */
public class Main {
    public static void main(String[] args) {
        // Практика #1 - использование перечисления с инициализацией
        System.out.println("=== Практика #1 - Инициализация элементов перечисления ===");
        CoffeeSize large = CoffeeSize.LARGE;
        System.out.println("Большой кофе: " + large.getVolume() + " мл, цена: " + large.getPrice() + " руб");

        // Практика #2 - использование перечисления с дополнительными методами
        System.out.println("\n=== Практика #2 - Перечисление с дополнительными методами ===");
        Day today = Day.MONDAY;
        System.out.println(today.getDescription());

        Day weekend = Day.SATURDAY;
        System.out.println(weekend.getDescription());
    }
}