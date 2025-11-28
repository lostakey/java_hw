/**
 * Практическая работа по final классам и методам в Java
 * @author Дмитрий Малышев
 * @since 2025
 */

/**
 * Практика #1 - final метод
 */
class Parent {
    // final метод - нельзя переопределять
    public final void finalMethod() {
        System.out.println("Это final метод родителя");
    }

    // обычный метод - можно переопределять
    public void normalMethod() {
        System.out.println("Обычный метод родителя");
    }
}

class Child extends Parent {
    // Можно переопределить обычный метод
    @Override
    public void normalMethod() {
        System.out.println("Переопределенный метод в подклассе");
    }

    // НЕЛЬЗЯ переопределить final метод
    // Ошибка компиляции:
    // @Override
    // public void finalMethod() {
    //     System.out.println("Попытка переопределить final метод");
    // }
}

/**
 * Практика #2 - final класс
 */
final class FinalClass {
    public void method() {
        System.out.println("Метод final класса");
    }
}

// НЕЛЬЗЯ наследовать от final класса
// Ошибка компиляции:
// class SubClass extends FinalClass {
//     public void newMethod() {
//         System.out.println("Метод подкласса");
//     }
// }

/**
 * Главный класс для демонстрации практики
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Практика #1 - final метод ===");
        Child child = new Child();
        child.finalMethod();   // Вызывается метод родителя
        child.normalMethod();  // Вызывается переопределенный метод

        System.out.println("\n=== Практика #2 - final класс ===");
        FinalClass obj = new FinalClass();
        obj.method();  // Можно использовать final класс
    }
}