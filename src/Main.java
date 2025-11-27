/**
 * Практическая работа по операторам условного перехода
 * @author Дмитрий Малышев
 * @since 2025
 */
public class Main {
    public static void main(String[] args) {
        // Практика #1 - Преобразование if-else в тернарный оператор
        int a = 2;

        // Исходный код с if-else
        int i1 = 0;
        if (a == 1) {
            i1 = 1;
        } else if (a == 2) {
            i1 = 2;
        } else {
            i1 = 3;
        }

        // Тернарный оператор
        int i2 = (a == 1) ? 1 : (a == 2) ? 2 : 3;

        System.out.println("if-else: " + i1);
        System.out.println("тернарный: " + i2);
    }
}