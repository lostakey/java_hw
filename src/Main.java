/**
 * Практическая работа по модификатору final в Java
 * @author Дмитрий Малышев
 * @since 2025
 */

// Класс A с разными способами инициализации final поля
class A {
    public final int a;

    // Вариант 1: Инициализация в конструкторе по умолчанию
    public A() {
        this.a = 10;
    }

    // Вариант 2: Инициализация в конструкторе с параметром
    public A(int value) {
        this.a = value;
    }

    // Вариант 3: Инициализация в блоке инициализации
    // {
    //     this.a = 20; // Этот вариант нельзя использовать одновременно с другими
    // }
}

// Класс B с другими способами инициализации
class B {
    // Вариант 4: Прямая инициализация при объявлении
    public final int a = 30;
}

// Класс C для демонстрации static final
class C {
    // Вариант 5: Прямая инициализация static final
    public static final int STATIC_A = 40;

    // Вариант 6: Инициализация static final в статическом блоке
    public static final int STATIC_B;
    static {
        STATIC_B = 50;
    }
}

/**
 * Главный класс для демонстрации инициализации final полей
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Практика #1 - Инициализация final полей ===\n");

        // Демонстрация разных способов инициализации
        A obj1 = new A(); // Инициализация в конструкторе по умолчанию
        System.out.println("obj1.a = " + obj1.a);

        A obj2 = new A(100); // Инициализация в параметризованном конструкторе
        System.out.println("obj2.a = " + obj2.a);

        B obj3 = new B(); // Прямая инициализация при объявлении
        System.out.println("obj3.a = " + obj3.a);

        // Демонстрация static final
        System.out.println("C.STATIC_A = " + C.STATIC_A);
        System.out.println("C.STATIC_B = " + C.STATIC_B);
    }
}