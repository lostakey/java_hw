/**
 * Практическая работа по абстрактным методам и логическим блокам в Java
 * @author Дмитрий Малышев
 * @since 2025
 */

// Абстрактный класс с абстрактным и неабстрактным методами
abstract class A {
    public void method1() {
        System.out.println("method1");
    }

    public abstract void method2();
}

// Класс, наследующий абстрактный класс
class B extends A {
    @Override
    public void method2() {
        System.out.println("method2");
    }
}

// Интерфейс с абстрактным методом
interface I {
    void method3();
}

// Класс, реализующий интерфейс
class C implements I {
    @Override
    public void method3() {
        System.out.println("method3");
    }
}

// Класс для демонстрации логических блоков
class LogicDemo {
    {
        System.out.println("logic (1) id= " + this.id);
    }

    static {
        System.out.println("static logic");
    }

    private int id = 1;

    public LogicDemo(int id) {
        this.id = id;
        System.out.println("ctor id= " + id);
    }

    {
        System.out.println("logic (2) id= " + id);
    }
}

/**
 * Главный класс для демонстрации
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Практика #1 - Логические блоки ===\n");

        System.out.println("Создаем объект LogicDemo:");
        new LogicDemo(100);

        System.out.println("\n=== Демонстрация абстрактных классов и интерфейсов ===");

        // Демонстрация абстрактного класса
        B b = new B();
        b.method1(); // Неабстрактный метод из абстрактного класса
        b.method2(); // Реализованный абстрактный метод

        // Демонстрация интерфейса
        C c = new C();
        c.method3(); // Реализованный метод интерфейса
    }
}

//Порядок выполнения:
//1. Статические блоки
//2. Логические блоки (в порядке объявления)
//3. Инициализация полей
//4. Конструктор

//Объяснение порядка вывода:
//1. static logic - статический блок выполняется первым при загрузке класса
//2. logic (1) id= 0 - первый логический блок, id еще не инициализирован (значение по умолчанию 0)
//3. logic (2) id= 1 - второй логический блок, id уже инициализирован значением 1
//4. ctor id= 100 - конструктор выполняется последним, устанавливает id = 100