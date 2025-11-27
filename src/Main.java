/**
 * Практическая работа по спецификаторам доступа в Java
 * @author Дмитрий Малышев
 * @since 2025
 */

// Класс для демонстрации разных уровней доступа
class AccessDemo {
    // private - доступ только внутри этого класса
    private String privateField = "private поле";

    // default (package-private) - доступ в том же пакете
    String defaultField = "default поле";

    // protected - доступ в том же пакете и подклассах
    protected String protectedField = "protected поле";

    // public - доступ отовсюду
    public String publicField = "public поле";

    // private метод - доступ только внутри класса
    private void privateMethod() {
        System.out.println("private метод: " + privateField);
    }

    // default метод - доступ в том же пакете
    void defaultMethod() {
        System.out.println("default метод: " + defaultField);
        privateMethod(); // Можно вызвать private метод внутри класса
    }

    // protected метод - доступ в пакете и подклассах
    protected void protectedMethod() {
        System.out.println("protected метод: " + protectedField);
    }

    // public метод - доступ отовсюду
    public void publicMethod() {
        System.out.println("public метод: " + publicField);
        privateMethod(); // Можно вызвать private метод внутри класса
    }

    // Метод для демонстрации доступа ко всем полям внутри класса
    public void demonstrateInternalAccess() {
        System.out.println("--- Внутри класса AccessDemo ---");
        System.out.println("privateField: " + privateField);
        System.out.println("defaultField: " + defaultField);
        System.out.println("protectedField: " + protectedField);
        System.out.println("publicField: " + publicField);
        privateMethod();
        defaultMethod();
        protectedMethod();
        publicMethod();
    }
}

// Подкласс в том же пакете
class SubClass extends AccessDemo {
    public void demonstrateSubclassAccess() {
        System.out.println("\n--- В подклассе (тот же пакет) ---");
        // System.out.println(privateField); // Ошибка - private недоступен
        System.out.println("defaultField: " + defaultField); // Доступно
        System.out.println("protectedField: " + protectedField); // Доступно
        System.out.println("publicField: " + publicField); // Доступно

        // privateMethod(); // Ошибка - private недоступен
        defaultMethod(); // Доступно
        protectedMethod(); // Доступно
        publicMethod(); // Доступно
    }
}

// Класс в том же пакете (не подкласс)
class SamePackageClass {
    public void demonstrateSamePackageAccess() {
        AccessDemo demo = new AccessDemo();
        System.out.println("\n--- В том же пакете (не подкласс) ---");
        // System.out.println(demo.privateField); // Ошибка - private недоступен
        System.out.println("defaultField: " + demo.defaultField); // Доступно
        System.out.println("protectedField: " + demo.protectedField); // Доступно
        System.out.println("publicField: " + demo.publicField); // Доступно

        // demo.privateMethod(); // Ошибка - private недоступен
        demo.defaultMethod(); // Доступно
        demo.protectedMethod(); // Доступно
        demo.publicMethod(); // Доступно
    }
}

/**
 * Главный класс для демонстрации спецификаторов доступа
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Практика #1 - Спецификаторы доступа ===\n");

        AccessDemo demo = new AccessDemo();

        // Демонстрация доступа из того же класса
        demo.demonstrateInternalAccess();

        // Демонстрация доступа из подкласса
        SubClass sub = new SubClass();
        sub.demonstrateSubclassAccess();

        // Демонстрация доступа из класса того же пакета
        SamePackageClass samePackage = new SamePackageClass();
        samePackage.demonstrateSamePackageAccess();

        // Демонстрация public доступа из любого места
        System.out.println("\n--- Public доступ из любого места ---");
        System.out.println("publicField: " + demo.publicField); // Только public доступен
        demo.publicMethod(); // Только public метод доступен

        // Попытка доступа к private, default, protected извне
        System.out.println("\n--- Попытка доступа к ограниченным членам ---");
        // Следующие строки вызовут ошибки компиляции:
        // System.out.println(demo.privateField);   // Ошибка
        // System.out.println(demo.defaultField);   // Ошибка (если бы это был другой пакет)
        // System.out.println(demo.protectedField); // Ошибка (если бы это был другой пакет)
        // demo.privateMethod();   // Ошибка
        // demo.defaultMethod();   // Ошибка (если бы это был другой пакет)
        // demo.protectedMethod(); // Ошибка (если бы это был другой пакет)

        System.out.println("Private, default и protected недоступны извне пакета");
    }
}