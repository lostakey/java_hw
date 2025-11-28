/**
 * Практическая работа по методам с переменным числом пароаметров
 * @author Дмитрий Малышев
 * @since 2025
 */

/**
 * Практика #1 - Перегруженные методы с переменным числом параметров
 */
class VarargsOverload {
    public void processValues(int... numbers) {
        System.out.print("int...: ");
        for (int num : numbers) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    public void processValues(String... strings) {
        System.out.print("String...: ");
        for (String str : strings) {
            System.out.print(str + " ");
        }
        System.out.println();
    }

    public void processValues(String prefix, int... numbers) {
        System.out.print("String, int...: " + prefix + " - ");
        for (int num : numbers) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}

/**
 * Главный класс для демонстрации практики
 */
public class Main {
    public static void main(String[] args) {
        VarargsOverload vo = new VarargsOverload();

        vo.processValues(1, 2, 3);
        vo.processValues("A", "B", "C");
        vo.processValues("Numbers", 10, 20);
    }
}