/**
 * Практическая работа по конструкторам и методам в Java
 * @author Дмитрий Малышев
 * @since 2025
 */

// Базовый класс для демонстрации конструкторов и методов
class Animal {
    private String name;
    private int age;

    // Конструктор по умолчанию
    public Animal() {
        this.name = "Неизвестно";
        this.age = 0;
        System.out.println("Вызван конструктор Animal()");
    }

    // Конструктор с параметрами
    public Animal(String name) {
        this.name = name;
        this.age = 0;
        System.out.println("Вызван конструктор Animal(String name)");
    }

    // Конструктор с двумя параметрами
    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
        System.out.println("Вызван конструктор Animal(String name, int age)");
    }

    // private конструктор (ограничение создания)
    private Animal(int age) {
        this.name = "Секретное животное";
        this.age = age;
    }

    // Методы с перегрузкой (overloading)
    public void makeSound() {
        System.out.println(name + " издает звук");
    }

    public void makeSound(String sound) {
        System.out.println(name + " издает звук: " + sound);
    }

    public void makeSound(int volume) {
        System.out.println(name + " издает звук громкостью " + volume + " dB");
    }

    public void makeSound(String sound, int volume) {
        System.out.println(name + " издает '" + sound + "' громкостью " + volume + " dB");
    }

    // Методы доступа
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    // Метод без возвращаемого значения
    public void displayInfo() {
        System.out.println("Животное: " + name + ", возраст: " + age + " лет");
    }

    // Метод с возвращаемым значением
    public String getInfo() {
        return "Животное: " + name + ", возраст: " + age + " лет";
    }
}

// Подкласс для демонстрации переопределения методов
class Dog extends Animal {
    private String breed;

    // Конструктор подкласса с вызовом super()
    public Dog() {
        super(); // Вызов конструктора родителя
        this.breed = "Неизвестная порода";
        System.out.println("Вызван конструктор Dog()");
    }

    // Конструктор с параметрами
    public Dog(String name, String breed) {
        super(name); // Вызов конструктора родителя с параметром
        this.breed = breed;
        System.out.println("Вызван конструктор Dog(String name, String breed)");
    }

    public Dog(String name, int age, String breed) {
        super(name, age); // Вызов конструктора родителя с двумя параметрами
        this.breed = breed;
        System.out.println("Вызван конструктор Dog(String name, int age, String breed)");
    }

    // Переопределение метода (override)
    @Override
    public void makeSound() {
        System.out.println(getName() + " гавкает");
    }

    // Переопределение метода с вызовом родительской версии
    @Override
    public void displayInfo() {
        super.displayInfo(); // Вызов метода родителя
        System.out.println("Порода: " + breed);
    }

    // Новый метод в подклассе
    public void fetch() {
        System.out.println(getName() + " приносит палку");
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }
}

// Еще один подкласс для демонстрации
class Cat extends Animal {
    private int lives = 9;

    public Cat(String name) {
        super(name);
    }

    // Переопределение метода
    @Override
    public void makeSound() {
        System.out.println(getName() + " мяукает");
    }

    // Переопределение метода с параметром
    @Override
    public void makeSound(String sound) {
        System.out.println(getName() + " говорит: " + sound + " (но это кот)");
    }

    // Специфичный метод для кота
    public void loseLife() {
        if (lives > 0) {
            lives--;
            System.out.println(getName() + " потерял жизнь. Осталось: " + lives);
        }
    }
}

/**
 * Главный класс для демонстрации конструкторов и методов
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Практика #1 - Конструкторы и методы ===\n");

        // Демонстрация перегрузки конструкторов
        System.out.println("--- Перегрузка конструкторов ---");
        Animal animal1 = new Animal();
        Animal animal2 = new Animal("Медведь");
        Animal animal3 = new Animal("Волк", 5);

        // Демонстрация перегрузки методов
        System.out.println("\n--- Перегрузка методов ---");
        animal2.makeSound();
        animal2.makeSound("Рррр");
        animal2.makeSound(80);
        animal2.makeSound("Гррр", 90);

        // Демонстрация конструкторов подкласса
        System.out.println("\n--- Конструкторы подкласса ---");
        Dog dog1 = new Dog();
        Dog dog2 = new Dog("Бобик", "Овчарка");
        Dog dog3 = new Dog("Шарик", 3, "Лабрадор");

        // Демонстрация переопределения методов
        System.out.println("\n--- Переопределение методов ---");
        Animal animalDog = new Dog("Рекс", "Дворняга"); // Полиморфизм
        animalDog.makeSound(); // Вызовется переопределенный метод Dog

        dog2.makeSound(); // Вызов переопределенного метода
        dog2.makeSound("Тяф!"); // Вызов перегруженного метода

        // Демонстрация вызова родительского метода
        System.out.println("\n--- Вызов родительского метода ---");
        dog2.displayInfo();

        // Демонстрация с классом Cat
        System.out.println("\n--- Демонстрация с Cat ---");
        Cat cat = new Cat("Мурзик");
        cat.makeSound(); // Переопределенный метод
        cat.makeSound("Мяу!"); // Переопределенный перегруженный метод
        cat.loseLife(); // Специфичный метод

        // Демонстрация методов с возвращаемыми значениями
        System.out.println("\n--- Методы с возвращаемыми значениями ---");
        String info = animal3.getInfo();
        System.out.println("Информация: " + info);

        // Метод без возвращаемого значения
        animal1.displayInfo();
    }
}