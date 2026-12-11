
package Zadanie3;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Task6 {

    @FunctionalInterface
    interface MyReducer<T> {
        T apply(T accumulator, T value);
    }

    public static <T> T reduce(
            List<T> values,
            T identity,
            MyReducer<T> reducer) {

        T result = identity;

        for (T value : values) {
            result = reducer.apply(result, value);
        }

        return result;
    }

    public static int readInt(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.print("Ошибка! Введите целое число: ");
            scanner.next();
        }

        int number = scanner.nextInt();
        scanner.nextLine();

        return number;
    }

    public static void run(Scanner scanner) {
        System.out.println("\n1. Объединение строк");

        List<String> words = new ArrayList<>();

        for (int i = 0; i < 3; i++) {
            System.out.print("Введите строку " + (i + 1) + ": ");
            words.add(scanner.nextLine());
        }

        String combined = reduce(
                words,
                "",
                (result, word) -> result + word
        );

        System.out.println("Исходный список: " + words);
        System.out.println("Общая строка: " + combined);


        System.out.println("\n2. Сумма чисел");

        List<Integer> numbers = new ArrayList<>();

        for (int i = 0; i < 3; i++) {
            System.out.print("Введите число " + (i + 1) + ": ");
            numbers.add(readInt(scanner));
        }

        Integer sum = reduce(
                numbers,
                0,
                (result, number) -> result + number
        );

        System.out.println("Исходный список: " + numbers);
        System.out.println("Сумма: " + sum);


        System.out.println("\n3. Подсчет элементов во вложенных списках");

        System.out.print("Сколько списков создать? ");
        int listCount = readInt(scanner);

        while (listCount < 0) {
            System.out.print("Количество не может быть отрицательным. Повторите ввод: ");
            listCount = readInt(scanner);
        }

        List<List<Integer>> lists = new ArrayList<>();

        for (int i = 0; i < listCount; i++) {
            System.out.println("\nСписок " + (i + 1));

            System.out.print("Количество элементов: ");
            int size = readInt(scanner);

            while (size < 0) {
                System.out.print("Количество не может быть отрицательным. Повторите ввод: ");
                size = readInt(scanner);
            }

            List<Integer> innerList = new ArrayList<>();

            for (int j = 0; j < size; j++) {
                System.out.print("Элемент " + (j + 1) + ": ");
                innerList.add(readInt(scanner));
            }

            lists.add(innerList);
        }

        List<Integer> allElements = reduce(
                lists,
                new ArrayList<>(),
                (result, currentList) -> {
                    List<Integer> combinedList = new ArrayList<>(result);
                    combinedList.addAll(currentList);
                    return combinedList;
                }
        );

        int totalCount = allElements.size();

        System.out.println("\nИсходные списки: " + lists);
        System.out.println("Общий список элементов: " + allElements);
        System.out.println("Общее количество элементов: " + totalCount);
    }
}
