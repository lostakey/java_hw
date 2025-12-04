/**
 * Практическая работа по абстракции и классу Object в Java
 * @author Дмитрий Малышев
 * @since 2025
 */

/**
 * Практика #1 - Переопределение equals()
 */
class Student {
    private String name;
    private int id;
    private int age;

    public Student(String name, int id, int age) {
        this.name = name;
        this.id = id;
        this.age = age;
    }

    /**
     * Правила реализации equals():
     * 1. Рефлексивность: x.equals(x) == true
     * 2. Симметричность: если x.equals(y) == true, то y.equals(x) == true
     * 3. Транзитивность: если x.equals(y) == true и y.equals(z) == true, то x.equals(z) == true
     * 4. Консистентность: повторные вызовы дают одинаковый результат
     * 5. Для null: x.equals(null) == false
     */
    @Override
    public boolean equals(Object obj) {
        // 1. Проверка рефлексивности (самого себя)
        if (this == obj) {
            return true;
        }

        // 5. Проверка на null
        if (obj == null) {
            return false;
        }

        // 2. Проверка типа
        if (getClass() != obj.getClass()) {
            return false;
        }

        // 3. Приведение типа
        Student other = (Student) obj;

        // 4. Сравнение полей
        // id - уникальный идентификатор
        if (id != other.id) {
            return false;
        }

        // name - может быть null
        if (name == null) {
            if (other.name != null) {
                return false;
            }
        } else if (!name.equals(other.name)) {
            return false;
        }

        // age - дополнительное поле
        if (age != other.age) {
            return false;
        }

        return true;
    }

    /**
     * hashCode() должен быть переопределен вместе с equals()
     * Правила:
     * 1. Консистентность: повторные вызовы дают одинаковый результат
     * 2. Если equals() == true, то hashCode() должен быть одинаковым
     * 3. Обратное не обязательно: одинаковый hashCode() не означает equals() == true
     */
    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + id;
        result = 31 * result + (name != null ? name.hashCode() : 0);
        result = 31 * result + age;
        return result;
    }

    /**
     * toString() для удобного представления объекта
     */
    @Override
    public String toString() {
        return "Student{name='" + name + "', id=" + id + ", age=" + age + "}";
    }
}

/**
 * Главный класс для демонстрации практики
 */
public class Main {
    public static void main(String[] args) {
        Student s1 = new Student("Иван", 1, 20);
        Student s2 = new Student("Иван", 1, 20);
        Student s3 = new Student("Петр", 2, 21);

        System.out.println("s1: " + s1);
        System.out.println("s2: " + s2);
        System.out.println("s3: " + s3);

        System.out.println("\nПроверка equals():");
        System.out.println("s1.equals(s2): " + s1.equals(s2)); // true
        System.out.println("s1.equals(s3): " + s1.equals(s3)); // false
        System.out.println("s1.equals(null): " + s1.equals(null)); // false
        System.out.println("s1.equals(s1): " + s1.equals(s1)); // true (рефлексивность)

        System.out.println("\nПроверка hashCode():");
        System.out.println("s1.hashCode() == s2.hashCode(): " + (s1.hashCode() == s2.hashCode()));
        System.out.println("s1.hashCode() == s3.hashCode(): " + (s1.hashCode() == s3.hashCode()));
    }
}