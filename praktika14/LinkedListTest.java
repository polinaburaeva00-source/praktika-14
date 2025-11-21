package praktika14;

import java.util.LinkedList;

public class LinkedListTest {
    public static void main(String[] args) {
        // Создание LinkedList
        LinkedList<String> cities = new LinkedList<>();

        // Добавление элементов различными способами
        cities.add("Москва");
        cities.add("Лондон");
        cities.addFirst("Париж");    // В начало
        cities.addLast("Берлин");    // В конец
        cities.add(2, "Рим");        // По индексу

        System.out.println("Исходный список: " + cities);

        // Получение элементов
        System.out.println("Первый элемент: " + cities.getFirst());
        System.out.println("Последний элемент: " + cities.getLast());
        System.out.println("Элемент с индексом 2: " + cities.get(2));

        // Альтернативные методы получения (без исключений)
        System.out.println("Первый элемент (peek): " + cities.peekFirst());
        System.out.println("Последний элемент (peek): " + cities.peekLast());

        // Размер списка
        System.out.println("Размер списка: " + cities.size());

        // Проверка на наличие элемента
        System.out.println("Содержит Москву: " + cities.contains("Москва"));

        // Удаление элементов различными способами
        cities.remove("Рим");                // По значению
        cities.removeFirst();                // Первый элемент
        cities.removeLast();                 // Последний элемент

        System.out.println("После удалений: " + cities);

        // Альтернативные методы удаления (без исключений)
        System.out.println("Удаленный первый (poll): " + cities.pollFirst());
        System.out.println("Удаленный последний (poll): " + cities.pollLast());

        System.out.println("Финальный список: " + cities);

        // Работа с пользовательскими объектами
        LinkedList<Person> people = new LinkedList<>();
        people.add(new Person("Анна", 25));
        people.addFirst(new Person("Иван", 30));
        people.addLast(new Person("Мария", 28));

        System.out.println("\nСписок людей:");
        for (Person person : people) {
            System.out.println(person);
        }

        // Удаление по индексу
        people.remove(1);
        System.out.println("После удаления второго элемента:");
        for (Person person : people) {
            System.out.println(person);
        }
    }
}

class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() { return name; }
    public int getAge() { return age; }

    @Override
    public String toString() {
        return name + " (" + age + " лет)";
    }
}
