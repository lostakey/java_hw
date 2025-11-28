/**
 * Практическая работа по использованию super и this в Java
 * @author Дмитрий Малышев
 * @since 2025
 */

/**
 * Практика #1 - Использование super
 */
class SuperClass {
    protected int value = 10;

    public SuperClass(int value) {
        this.value = value;
    }

    public void display() {
        System.out.println("Метод SuperClass: " + value);
    }
}

class SubClass extends SuperClass {
    private int value = 20;

    // 1. Обращение к конструктору суперкласса
    public SubClass() {
        super(5); // вызов конструктора суперкласса
    }

    public void demonstrateSuper() {
        // 2. Доступ к полю суперкласса
        System.out.println("Поле подкласса: " + this.value);
        System.out.println("Поле суперкласса: " + super.value);

        // 3. Доступ к методу суперкласса
        super.display();
    }
}

/**
 * Практика #2 - Цепочка наследования
 */
class A {
    int a = 1;
    void method() {
        System.out.println("Метод класса A, a = " + a);
    }
}

class B extends A {
    // Переменная a и method() не определены - наследуются из A
}

class C extends B {
    void method() {
        // Обращение к полю и методу класса A через super
        int a = super.a;        // поле из A
        super.method();         // метод из A
        System.out.println("Метод класса C, a = " + a);
    }
}

/**
 * Практика #3 - Использование this()
 */
class Example {
    int a;
    int b;
    int c;
    int z;

    public Example() {
        this(0, 0, 0); // вызов конструктора с тремя параметрами
    }

    public Example(int a) {
        this(a, 0, 0); // вызов конструктора с тремя параметрами
    }

    public Example(int a, int b) {
        this(a, b, 0); // вызов конструктора с тремя параметрами
    }

    public Example(int a, int b, int c) {
        this.a = a;
        this.b = b;
        this.c = c;
        this.z = 1;
    }
}

/**
 * Главный класс для демонстрации практики
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Практика #1 - Использование super ===");
        SubClass sub = new SubClass();
        sub.demonstrateSuper();

        System.out.println("\n=== Практика #2 - Цепочка наследования ===");
        C c = new C();
        c.method();

        System.out.println("\n=== Практика #3 - Использование this() ===");
        Example ex1 = new Example();
        Example ex2 = new Example(10);
        Example ex3 = new Example(10, 20);
        Example ex4 = new Example(10, 20, 30);

        System.out.println("ex1: a=" + ex1.a + ", b=" + ex1.b + ", c=" + ex1.c);
        System.out.println("ex4: a=" + ex4.a + ", b=" + ex4.b + ", c=" + ex4.c);
    }
}