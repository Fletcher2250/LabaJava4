import java.util.Scanner;
import Zadanie1.Box;
import Zadanie1.Storage;

import Zadanie2.Point3D;
import Zadanie2.Task3;

import Zadanie3.Task4;
import Zadanie3.Task5;
import Zadanie3.Task6;
import Zadanie3.Task7;
public class Main {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            System.out.println("-------Лабораторная работа 4-------");
            System.out.println("1. Задача 1.1 - Обобщеная коробка");
            System.out.println("2. Задача 1.2 — Хранилище без null");
            System.out.println("3. Задача 2.3 - Начало отсчета");
            System.out.println("4. Задача 3.1 - Функция");
            System.out.println("5. Задача 3.2 - Фильтр");
            System.out.println("6. Задача 3.3 - Скоращение");
            System.out.println("7. Задача 3.4 - Коллекционирование");
            System.out.println("0. Выход");
            System.out.print("Выберите пункт: ");

            int choice = readInt();

            switch (choice) {

                case 1:
                    task1();
                    break;
                case 2:
                    task2();
                    break;
                case 3:
                    Task3.run();
                    break;
                case 4:
                    Task4.run(scanner);
                    break;
                case 5:
                    Task5.run(scanner);
                    break;
                case 6:
                    Task6.run(scanner);
                    break;
                case 7:
                    Task7.run(scanner);
                    break;
                case 0:
                    running = false;
                    System.out.println("Программа завершена.");
                    break;

                default:
                    System.out.println("Такого пункта меню нет!");
            }
        }

        scanner.close();
    }

    public static int readInt() {

        while (!scanner.hasNextInt()) {
            System.out.print("Ошибка! Введите целое число: ");
            scanner.next();
        }

        int number = scanner.nextInt();
        scanner.nextLine();

        return number;
    }

    public static Integer readNullableInt() {
        while (true) {
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("null")) {
                return null;
            }

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.print(
                        "Ошибка! Введите целое число или null: "
                );
            }
        }
    }
    // Задача 1.1 ------------------------------------------------------------------------------------------------------
    public static void task1() {
        Box<Integer> box = new Box<>();

        System.out.print("Введите целое число для коробки: ");
        int number = readInt();

        box.put(number);

        System.out.println("\n" + box);

        extractValue(box);

        System.out.println("\nПосле извлечения:");
        System.out.println(box);

        try {
            box.get();
        } catch (IllegalStateException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        System.out.print("\nВведите новое число для коробки: ");
        int newNumber = readInt();

        box.put(newNumber);

        System.out.println("После помещения нового значения:");
        System.out.println(box);
    }

    public static void extractValue(Box<Integer> box) {

        Integer value = box.get();

        System.out.println("Извлеченное значение: " + value);
    }

    // Задача 1.2 ------------------------------------------------------------------------------------------------------
    public static void task2() {
        System.out.print(
                "Введите значение для первого хранилища чисел (null): "
        );
        Integer firstNumber = readNullableInt();

        Storage<Integer> numberStorage1 =
                new Storage<>(firstNumber);

        showNumberStorage(numberStorage1, 0);

        System.out.print(
                "\nВведите значение для второго хранилища чисел (99): "
        );
        Integer secondNumber = readNullableInt();

        Storage<Integer> numberStorage2 =
                new Storage<>(secondNumber);

        showNumberStorage(numberStorage2, -1);

        System.out.print(
                "\nВведите значение для первого хранилища строк (null): "
        );
        String firstText = readNullableString();

        Storage<String> stringStorage1 =
                new Storage<>(firstText);

        showStringStorage(stringStorage1, "default");

        System.out.print(
                "\nВведите значение для второго хранилища строк (hello): "
        );
        String secondText = readNullableString();

        Storage<String> stringStorage2 =
                new Storage<>(secondText);

        showStringStorage(stringStorage2, "hello world");
    }

    public static String readNullableString() {
        String input = scanner.nextLine();

        if (input.equalsIgnoreCase("null")) {
            return null;
        }

        return input;
    }

    public static void showNumberStorage(
            Storage<Integer> storage, int alternative
    ) {
        Integer result = storage.getOrDefault(alternative);

        System.out.println("Результат: " + result);
    }

    public static void showStringStorage(
            Storage<String> storage, String alternative
    ) {
        String result = storage.getOrDefault(alternative);

        System.out.println("Результат: " + result);
    }
}
