package praktika14;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class ArrayListTest {
    public static void main(String[] args) {
        // Создание ArrayList
        ArrayList<String> countries = new ArrayList<>();

        // Добавление элементов
        countries.add("Россия");
        countries.add("Германия");
        countries.add("Франция");
        countries.add("Италия");
        countries.add(1, "Испания"); // Добавление по индексу 1

        System.out.println("Исходный список: " + countries);

        // Получение элемента по индексу
        System.out.println("Элемент с индексом 2: " + countries.get(2));

        // Изменение элемента
        countries.set(2, "Португалия");
        System.out.println("После изменения: " + countries);

        // Размер списка
        System.out.println("Размер списка: " + countries.size());

        // Поиск элементов
        System.out.println("Индекс России: " + countries.indexOf("Россия"));
        System.out.println("Содержит Францию: " + countries.contains("Франция"));

        // Сортировка
        Collections.sort(countries);
        System.out.println("После сортировки: " + countries);

        // Удаление элементов
        countries.remove("Италия");
        countries.remove(0);
        System.out.println("После удаления: " + countries);

        // Создание подсписка
        ArrayList<String> subList = new ArrayList<>(countries.subList(0, 2));
        System.out.println("Подсписок: " + subList);

        // Преобразование в массив
        Object[] array = countries.toArray();
        System.out.println("Массив: ");
        for (Object obj : array) {
            System.out.println(obj);
        }

        // Очистка списка
        countries.clear();
        System.out.println("После очистки: " + countries);
        System.out.println("Пустой список: " + countries.isEmpty());
    }
}
