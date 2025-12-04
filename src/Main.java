/**
 * Практическая работа по аннотациям в Java
 * @author Дмитрий Малышев
 * @since 2025
 */

/*
 * Практика #1 - Ответ:
 *
 * 1. @Override - указывает, что метод переопределяет метод родительского класса.
 *    Цель: помощь компилятору в обнаружении ошибок при переопределении.
 *    Примеры ошибок, которые помогает найти:
 *    - Опечатка в имени метода
 *    - Несовпадение сигнатуры (параметров)
 *    - Попытка переопределить приватный метод
 *
 * 2. @Deprecated - помечает устаревший код (метод, класс, поле).
 *    Цель: предупредить других разработчиков, что этот код не рекомендуется использовать.
 *    Компилятор выдаст предупреждение при использовании помеченного элемента.
 *
 * 3. @SuppressWarnings - подавляет предупреждения компилятора.
 *    Цель: убрать конкретные предупреждения, когда программист уверен в безопасности кода.
 *    Примеры: @SuppressWarnings("deprecation"), @SuppressWarnings("unchecked")
 */

// Пример @Override
class ParentClass {
    public void display() {
        System.out.println("Родительский метод");
    }
}

class ChildClass extends ParentClass {
    @Override
    public void display() {
        System.out.println("Переопределенный метод");
    }
}

// Пример @Deprecated
class ExampleClass {
    @Deprecated
    public void oldMethod() {
        System.out.println("Устаревший метод");
    }

    public void newMethod() {
        System.out.println("Новый метод");
    }
}

// Пример @SuppressWarnings
class WarningClass {
    @SuppressWarnings("deprecation")
    public void useDeprecatedMethod() {
        ExampleClass obj = new ExampleClass();
        obj.oldMethod(); // Без @SuppressWarnings было бы предупреждение
    }
}

/**
 * Главный класс для демонстрации
 */
public class Main {
    public static void main(String[] args) {
        // Демонстрация @Override
        ChildClass child = new ChildClass();
        child.display();

        // Демонстрация @Deprecated
        ExampleClass example = new ExampleClass();
        // example.oldMethod(); // Вызовет предупреждение компилятора

        // Демонстрация @SuppressWarnings
        WarningClass warning = new WarningClass();
        warning.useDeprecatedMethod();
    }
}