/**
 * Практическая работа по параметризованным классам в Java
 * @author Дмитрий Малышев
 * @since 2025
 */

// Базовый параметризованный класс
class Wrapper<T> {
    private T item;

    public void setItem(T item) {
        this.item = item;
    }

    public T getItem() {
        return item;
    }
}

// Класс с ограничением extends
class NumberWrapper<T extends Number> {
    private T number;

    public NumberWrapper(T number) {
        this.number = number;
    }

    public double getSquare() {
        return number.doubleValue() * number.doubleValue();
    }
}

// Иерархия классов для демонстрации extends/super
class Animal {
    public void sound() {
        System.out.println("Animal sound");
    }
}

class Dog extends Animal {
    @Override
    public void sound() {
        System.out.println("Woof!");
    }
}

class Cat extends Animal {
    @Override
    public void sound() {
        System.out.println("Meow!");
    }
}

// Класс для демонстрации super
class AnimalContainer<T> {
    private T animal;

    public void setAnimal(T animal) {
        this.animal = animal;
    }

    public T getAnimal() {
        return animal;
    }
}

/**
 * Главный класс для демонстрации параметризованных классов
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Практика #1 - instanceof с параметризованными классами ===\n");

        // Создание объектов параметризованных классов
        Wrapper<Integer> intWrapper = new Wrapper<>();
        intWrapper.setItem(42);

        Wrapper<String> strWrapper = new Wrapper<>();
        strWrapper.setItem("Hello");

        // Использование instanceof
        System.out.println("intWrapper instanceof Wrapper: " + (intWrapper instanceof Wrapper));
        // Ошибка компиляции - нельзя использовать параметризованный тип в instanceof
        // System.out.println("intWrapper instanceof Wrapper<Integer>: " + (intWrapper instanceof Wrapper<Integer>));

        // Правильное использование - проверка типа через getItem()
        if (intWrapper.getItem() instanceof Integer) {
            System.out.println("intWrapper содержит Integer: " + intWrapper.getItem());
        }

        if (strWrapper.getItem() instanceof String) {
            System.out.println("strWrapper содержит String: " + strWrapper.getItem());
        }

        System.out.println("\n=== Практика #2 - <? extends T> и <? super T> ===\n");

        // Демонстрация <? extends T>
        System.out.println("--- <? extends Animal> ---");
        AnimalContainer<Dog> dogContainer = new AnimalContainer<>();
        dogContainer.setAnimal(new Dog());

        AnimalContainer<Cat> catContainer = new AnimalContainer<>();
        catContainer.setAnimal(new Cat());

        // Метод принимающий <? extends Animal>
        processAnimalsExtends(dogContainer);
        processAnimalsExtends(catContainer);

        // Демонстрация <? super T>
        System.out.println("\n--- <? super Dog> ---");
        AnimalContainer<Animal> animalContainer = new AnimalContainer<>();
        animalContainer.setAnimal(new Animal());

        AnimalContainer<Dog> dogContainer2 = new AnimalContainer<>();
        dogContainer2.setAnimal(new Dog());

        // Метод принимающий <? super Dog>
        processAnimalsSuper(animalContainer);
        processAnimalsSuper(dogContainer2);
        // processAnimalsSuper(catContainer); // Ошибка - Cat не подходит для <? super Dog>
    }

    // <? extends T> - чтение безопасно, запись опасна
    public static void processAnimalsExtends(AnimalContainer<? extends Animal> container) {
        Animal animal = container.getAnimal(); // Безопасное чтение
        animal.sound();
        // container.setAnimal(new Dog()); // Ошибка компиляции - нельзя записывать
    }

    // <? super T> - запись безопасна, чтение ограничено
    public static void processAnimalsSuper(AnimalContainer<? super Dog> container) {
        container.setAnimal(new Dog()); // Безопасная запись Dog
        // Dog dog = container.getAnimal(); // Ошибка - может вернуть Animal
        Object obj = container.getAnimal(); // Только Object безопасен
        System.out.println("Записан Dog в контейнер <? super Dog>");
    }
}