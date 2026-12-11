package Zadanie2;

import java.util.Scanner;
import Zadanie1.Box;

public class Task3 {
    private static Scanner scanner = new Scanner(System.in);

    public static void putPoint(
            Box<? super Point3D> box,
            double x,
            double y,
            double z) {

        Point3D point = new Point3D(x, y, z);

        box.put(point);

        System.out.println("Точка помещена в коробку: " + point);
    }

    public static double readDouble() {
        while (!scanner.hasNextDouble()) {
            System.out.print("Ошибка! Введите число: ");
            scanner.next();
        }

        double number = scanner.nextDouble();
        scanner.nextLine();

        return number;
    }

    public static void run() {

        System.out.print("Введите координату X: ");
        double x = readDouble();

        System.out.print("Введите координату Y: ");
        double y = readDouble();

        System.out.print("Введите координату Z: ");
        double z = readDouble();

        Box<Point3D> pointBox = new Box<>();
        Box<Object> objectBox = new Box<>();

        System.out.println("\nПервая коробка — Box<Point3D>:");
        putPoint(pointBox, x, y, z);
        System.out.println(pointBox);

        System.out.println("\nВторая коробка — Box<Object>:");
        putPoint(objectBox, x, y, z);
        System.out.println(objectBox);
    }
}