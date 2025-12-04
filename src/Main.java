/**
 * Практическая работа по собственным исключениям в Java
 * @author Дмитрий Малышев
 * @since 2025
 */

// Практика #1 - Собственный класс исключения
class InvalidAgeException extends Exception {
    // Конструктор 1: Без параметров
    public InvalidAgeException() {
        super("Неверный возраст");
    }

    // Конструктор 2: С сообщением
    public InvalidAgeException(String message) {
        super(message);
    }

    // Конструктор 3: С сообщением и причиной
    public InvalidAgeException(String message, Throwable cause) {
        super(message, cause);
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Практика #1 - Собственное исключение ===\n");

        try {
            registerUser("Иван", -5);
        } catch (InvalidAgeException e) {
            System.out.println("Поймано исключение: " + e.getClass().getSimpleName());
            System.out.println("Сообщение: " + e.getMessage());
        }

        try {
            registerUser("Мария", 150);
        } catch (InvalidAgeException e) {
            System.out.println("\nПоймано исключение: " + e.getClass().getSimpleName());
            System.out.println("Сообщение: " + e.getMessage());
        }
    }

    private static void registerUser(String name, int age) throws InvalidAgeException {
        if (age < 0) {
            throw new InvalidAgeException("Возраст не может быть отрицательным: " + age);
        }
        if (age > 120) {
            throw new InvalidAgeException("Возраст слишком большой: " + age);
        }
        System.out.println("Пользователь " + name + " зарегистрирован с возрастом " + age);
    }
}