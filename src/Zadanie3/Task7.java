
package Zadanie3;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Scanner;
import java.util.function.Supplier;
import java.util.function.BiConsumer;

public class Task7 {

    public static <T, P> P collect(
            List<T> values,
            Supplier<P> collectionFactory,
            BiConsumer<P, ? super T> accumulator) {

        P result = collectionFactory.get();

        for (T value : values) {
            accumulator.accept(result, value);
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

        System.out.println("\n1. Разделение чисел на положительные и отрицательные");

        List<Integer> numbers = new ArrayList<>();

        for (int i = 0; i < 3; i++) {
            System.out.print("Введите число " + (i + 1) + ": ");
            int number = readInt(scanner);

            while (number == 0) {
                System.out.print("Введите ненулевое число: ");
                number = readInt(scanner);
            }

            numbers.add(number);
        }

        Map<String, List<Integer>> groupedNumbers = collect(
                numbers,
                HashMap::new,
                (map, number) -> {
                    String key = number > 0
                            ? "Положительные"
                            : "Отрицательные";

                    map.computeIfAbsent(key, k -> new ArrayList<>())
                            .add(number);
                }
        );

        System.out.println("Исходный список: " + numbers);
        System.out.println("Результат: " + groupedNumbers);


        System.out.println("\n2. Разделение строк по длине");

        List<String> words = new ArrayList<>();

        for (int i = 0; i < 4; i++) {
            System.out.print("Введите строку " + (i + 1) + ": ");
            words.add(scanner.nextLine());
        }

        Map<Integer, List<String>> groupedWords = collect(
                words,
                HashMap::new,
                (map, word) -> map.computeIfAbsent(
                        word.length(),
                        k -> new ArrayList<>()
                ).add(word)
        );

        System.out.println("Исходный список: " + words);
        System.out.println("Результат группировки:");

        for (Map.Entry<Integer, List<String>> entry : groupedWords.entrySet()) {
            System.out.println(
                    "Длина " + entry.getKey() + ": " + entry.getValue()
            );
        }


        System.out.println("\n3. Удаление повторяющихся строк");

        List<String> repeatedWords = new ArrayList<>();

        for (int i = 0; i < 4; i++) {
            System.out.print("Введите строку " + (i + 1) + ": ");
            repeatedWords.add(scanner.nextLine());
        }

        Set<String> uniqueWords = collect(
                repeatedWords,
                LinkedHashSet::new,
                Set::add
        );

        System.out.println("Исходный список: " + repeatedWords);
        System.out.println("Результат без повторений: " + uniqueWords);
    }
}
