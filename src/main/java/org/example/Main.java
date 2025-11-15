package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        MyHashMap<String, Integer> map = new MyHashMap<>();

        // Тестирование метода put
        map.put("one", 1);
        map.put("two", 2);
        map.put("three", 3);
        map.put("four", 4);

        System.out.println("После добавления элементов:");
        map.printMap();

        // Тестирование метода get
        System.out.println("\nЗначение для ключа 'two': " + map.get("two"));
        System.out.println("Значение для ключа 'five': " + map.get("five"));

        // Тестирование метода remove
        Integer removed = map.remove("three");
        System.out.println("\nУдален элемент с ключом 'three': " + removed);

        System.out.println("\nПосле удаления:");
        map.printMap();

        // Тестирование обновления значения
        map.put("two", 22);
        System.out.println("\nПосле обновления значения для 'two':");
        map.printMap();

        System.out.println("\nРазмер map: " + map.size());
        System.out.println("Пуст ли map: " + map.isEmpty());
    }
}
