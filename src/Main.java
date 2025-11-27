import java.util.Arrays;

/**
 * Практическая работа по массивам в Java
 * @author Дмитрий Малышев
 * @since 2025
 */
public class Main {
    public static void main(String[] args) {
        // Практика #1 - Присвоение массивов
        demonstrateArrayAssignment();

        // Практика #2 - Класс Arrays
        demonstrateArraysClass();
    }

    /**
     * Практика #1 - Присвоение массивов
     */
    private static void demonstrateArrayAssignment() {
        System.out.println("=== Практика #1 - Присвоение массивов ===");

        int a1[] = {1, 2, 3, 4, 5};
        int a2[] = {6, 7, 8, 9, 10};

        System.out.println("До присвоения:");
        System.out.println("a1: " + Arrays.toString(a1));
        System.out.println("a2: " + Arrays.toString(a2));

        a1 = a2; // a1 теперь ссылается на тот же массив, что и a2

        System.out.println("После a1 = a2:");
        System.out.println("a1: " + Arrays.toString(a1));
        System.out.println("a2: " + Arrays.toString(a2));

        // Изменяем a2
        a2[0] = 100;
        System.out.println("После a2[0] = 100:");
        System.out.println("a1: " + Arrays.toString(a1)); // a1 тоже изменился
        System.out.println("a2: " + Arrays.toString(a2));
    }

    /**
     * Практика #2 - Класс Arrays
     */
    private static void demonstrateArraysClass() {
        System.out.println("\n=== Практика #2 - Класс Arrays ===");

        int[] arr = {5, 3, 8, 1, 9, 2};

        // toString() - строковое представление массива
        System.out.println("Arrays.toString(): " + Arrays.toString(arr));

        // sort() - сортировка массива
        Arrays.sort(arr);
        System.out.println("После Arrays.sort(): " + Arrays.toString(arr));

        // binarySearch() - бинарный поиск (массив должен быть отсортирован)
        int index = Arrays.binarySearch(arr, 8);
        System.out.println("Arrays.binarySearch(arr, 8): " + index);

        // equals() - сравнение массивов
        int[] arr1 = {1, 2, 3};
        int[] arr2 = {1, 2, 3};
        int[] arr3 = {1, 2, 4};
        System.out.println("Arrays.equals(arr1, arr2): " + Arrays.equals(arr1, arr2));
        System.out.println("Arrays.equals(arr1, arr3): " + Arrays.equals(arr1, arr3));

        // compare() - сравнение массивов
        System.out.println("Arrays.compare(arr1, arr2): " + Arrays.compare(arr1, arr2));
        System.out.println("Arrays.compare(arr1, arr3): " + Arrays.compare(arr1, arr3));
        System.out.println("Arrays.compare(arr3, arr1): " + Arrays.compare(arr3, arr1));
    }

}