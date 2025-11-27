// Демонстрация принципа Лисков
public class Main {
    public static void main(String[] args) {
        // Создание объектов разных классов
        Shape rectangle = new Rectangle(5, 3);
        Shape square = new Square(4);

        // Демонстрация взаимозаменяемости через общий интерфейс
        System.out.println("Площадь прямоугольника: " + rectangle.getArea());
        System.out.println("Площадь квадрата: " + square.getArea());
    }
}