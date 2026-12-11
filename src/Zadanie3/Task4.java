package Zadanie3;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Task4 {

    @FunctionalInterface
    interface MyFunction<T, P> {
        P apply(T value);
    }

    public static <T, P> List<P> transform(
            List<T> values,
            MyFunction<? super T, ? extends P> function) {

        List<P> result = new ArrayList<>();

        for (T value : values) {
            result.add(function.apply(value));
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
        System.out.println("\n1. Получение длины каждой строки");

        List<String> words = new ArrayList<>();

        for (int i = 0; i < 3; i++) {
            System.out.print("Введите строку " + (i + 1) + ": ");
            words.add(scanner.nextLine());
        }

        List<Integer> lengths = transform(
                words,
                text -> text.length()
        );

        System.out.println("Исходный список: " + words);
        System.out.println("Результат: " + lengths);


        System.out.println("\n2. Преобразование чисел");

        List<Integer> numbers = new ArrayList<>();

        for (int i = 0; i < 3; i++) {
            System.out.print("Введите число " + (i + 1) + ": ");
            numbers.add(readInt(scanner));
        }

        List<Integer> positiveNumbers = transform(
                numbers,
                number -> Math.abs(number)
        );

        System.out.println("Исходный список: " + numbers);
        System.out.println("Результат: " + positiveNumbers);


        System.out.println("\n3. Поиск максимальных значений массивов");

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
                System.out.print("Массив должен содержать хотя бы один элемент. Повторите ввод: ");
                size = readInt(scanner);
            }

            int[] array = new int[size];

            for (int j = 0; j < size; j++) {
                System.out.print("Элемент " + (j + 1) + ": ");
                array[j] = readInt(scanner);
            }

            arrays.add(array);
        }

        List<Integer> maximums = transform(
                arrays,
                array -> {
                    int max = array[0];

                    for (int value : array) {
                        if (value > max) {
                            max = value;
                        }
                    }

                    return max;
                }
        );

        System.out.println("\nМаксимальные значения массивов:");

        for (int i = 0; i < arrays.size(); i++) {
            System.out.print("Массив " + (i + 1) + ": ");

            for (int value : arrays.get(i)) {
                System.out.print(value + " ");
            }

            System.out.println("-> максимум: " + maximums.get(i));
        }

        System.out.println("Итоговый список: " + maximums);
    }
}
