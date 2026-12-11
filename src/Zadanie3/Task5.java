
package Zadanie3;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Task5 {

    @FunctionalInterface
    interface MyPredicate<T> {
        boolean test(T value);
    }

    public static <T> List<T> filter(
            List<T> values,
            MyPredicate<? super T> predicate) {

        List<T> result = new ArrayList<>();

        for (T value : values) {
            if (predicate.test(value)) {
                result.add(value);
            }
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

        System.out.println("\n1. Фильтрация строк");

        List<String> words = new ArrayList<>();

        for (int i = 0; i < 3; i++) {
            System.out.print("Введите строку " + (i + 1) + ": ");
            words.add(scanner.nextLine());
        }

        List<String> filteredWords = filter(
                words,
                text -> text.length() >= 3
        );

        System.out.println("Исходный список: " + words);
        System.out.println("Результат: " + filteredWords);


        System.out.println("\n2. Фильтрация чисел");

        List<Integer> numbers = new ArrayList<>();

        for (int i = 0; i < 3; i++) {
            System.out.print("Введите число " + (i + 1) + ": ");
            numbers.add(readInt(scanner));
        }

        List<Integer> filteredNumbers = filter(
                numbers,
                number -> number <= 0
        );

        System.out.println("Исходный список: " + numbers);
        System.out.println("Результат: " + filteredNumbers);


        System.out.println("\n3. Фильтрация массивов");

        System.out.print("Сколько массивов создать? ");
        int arrayCount = readInt(scanner);

        while (arrayCount <= 0) {
            System.out.print("Количество должно быть больше нуля. Повторите ввод: ");
            arrayCount = readInt(scanner);
        }

        List<int[]> arrays = new ArrayList<>();

        for (int i = 0; i < arrayCount; i++) {
            System.out.println("\nМассив " + (i + 1));

            System.out.print("Введите количество элементов: ");
            int size = readInt(scanner);

            while (size <= 0) {
                System.out.print("Размер должен быть больше нуля. Повторите ввод: ");
                size = readInt(scanner);
            }

            int[] array = new int[size];

            for (int j = 0; j < size; j++) {
                System.out.print("Элемент " + (j + 1) + ": ");
                array[j] = readInt(scanner);
            }

            arrays.add(array);
        }

        List<int[]> filteredArrays = filter(
                arrays,
                array -> {
                    for (int value : array) {
                        if (value > 0) {
                            return false;
                        }
                    }
                    return true;
                }
        );

        System.out.println("\nМассивы без положительных элементов:");

        for (int[] array : filteredArrays) {
            System.out.print("[");
            for (int i = 0; i < array.length; i++) {
                System.out.print(array[i]);
                if (i < array.length - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println("]");
        }

        System.out.println("Количество подходящих массивов: " + filteredArrays.size());
    }
}
