/**
 * Практическая работа по пакетам и внутренним классам в Java
 * @author Дмитрий Малышев
 * @since 2025
 */

/**
 * Класс, демонстрирующий внутренние классы с разными спецификаторами доступа
 */
class OuterClass {
    private String outerPrivate = "outer private";
    String outerPackage = "outer package";
    protected String outerProtected = "outer protected";
    public String outerPublic = "outer public";

    // Практика #1 - внутренние классы с разными спецификаторами доступа

    // 1. Приватный внутренний класс - доступен только внутри OuterClass
    private class PrivateInnerClass {
        private String innerField = "private inner";

        public void showAccess() {
            System.out.println("PrivateInnerClass имеет доступ к:");
            System.out.println("  " + outerPrivate);   // Да
            System.out.println("  " + outerPackage);   // Да
            System.out.println("  " + outerProtected); // Да
            System.out.println("  " + outerPublic);    // Да
        }
    }

    // 2. Класс с доступом по умолчанию - доступен в том же пакете
    class PackageInnerClass {
        String innerField = "package inner";

        public void showAccess() {
            System.out.println("PackageInnerClass имеет доступ к:");
            System.out.println("  " + outerPrivate);   // Да
            System.out.println("  " + outerPackage);   // Да
            System.out.println("  " + outerProtected); // Да
            System.out.println("  " + outerPublic);    // Да
        }
    }

    // 3. Защищенный внутренний класс
    protected class ProtectedInnerClass {
        protected String innerField = "protected inner";

        public void showAccess() {
            System.out.println("ProtectedInnerClass имеет доступ к:");
            System.out.println("  " + outerPrivate);   // Да
            System.out.println("  " + outerPackage);   // Да
            System.out.println("  " + outerProtected); // Да
            System.out.println("  " + outerPublic);    // Да
        }
    }

    // 4. Публичный внутренний класс
    public class PublicInnerClass {
        public String innerField = "public inner";

        public void showAccess() {
            System.out.println("PublicInnerClass имеет доступ к:");
            System.out.println("  " + outerPrivate);   // Да
            System.out.println("  " + outerPackage);   // Да
            System.out.println("  " + outerProtected); // Да
            System.out.println("  " + outerPublic);    // Да
        }
    }

    // Практика #2 - доступ внутреннего класса к внешнему классу
    public void demonstrateInnerToOuterAccess() {
        PrivateInnerClass privateInner = new PrivateInnerClass();
        privateInner.showAccess();
    }

    // Практика #3 - доступ внешнего класса к внутреннему
    public void accessInnerClassMembers() {
        // Создаем объект внутреннего класса
        PublicInnerClass publicInner = new PublicInnerClass();

        // Доступ к полям внутреннего класса
        System.out.println("\nДоступ внешнего класса к внутреннему:");

        // Доступ зависит от спецификаторов внутреннего класса:

        // 1. К приватному полю - только если внутренний класс в том же файле
        // privateInner.innerField // Нельзя - private в другом классе

        // 2. К полю с доступом по умолчанию - если в том же пакете
        PackageInnerClass packageInner = new PackageInnerClass();
        System.out.println("Доступ к package полю: " + packageInner.innerField);

        // 3. К защищенному полю
        ProtectedInnerClass protectedInner = new ProtectedInnerClass();
        System.out.println("Доступ к protected полю: " + protectedInner.innerField);

        // 4. К публичному полю
        System.out.println("Доступ к public полю: " + publicInner.innerField);
    }
}

/**
 * Главный класс для демонстрации практики
 */
public class Main {
    public static void main(String[] args) {
        OuterClass outer = new OuterClass();

        System.out.println("=== Практика #1 - Спецификаторы доступа внутренних классов ===\n");

        // Доступ к внутренним классам из другого класса

        // 1. Приватный внутренний класс - недоступен
        // OuterClass.PrivateInnerClass privateInner = outer.new PrivateInnerClass(); // Ошибка

        // 2. Класс с доступом по умолчанию - доступен в том же файле
        OuterClass.PackageInnerClass packageInner = outer.new PackageInnerClass();
        packageInner.showAccess();

        // 3. Защищенный внутренний класс
        OuterClass.ProtectedInnerClass protectedInner = outer.new ProtectedInnerClass();
        protectedInner.showAccess();

        // 4. Публичный внутренний класс
        OuterClass.PublicInnerClass publicInner = outer.new PublicInnerClass();
        publicInner.showAccess();

        System.out.println("\n=== Практика #2 - Доступ внутреннего класса к внешнему ===\n");
        outer.demonstrateInnerToOuterAccess();

        System.out.println("\n=== Практика #3 - Доступ внешнего класса к внутреннему ===\n");
        outer.accessInnerClassMembers();
    }
}