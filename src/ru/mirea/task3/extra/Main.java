package ru.mirea.task3.extra;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

public final class Main {
    record Point(double x, double y) {}

    record Circle(Point center, double radius) {
        double circumference() { return 2 * Math.PI * radius; }
    }

    static final class Tester {
        private final Circle[] circles;
        private final int count;

        Tester(Circle... circles) {
            this.circles = circles.clone();
            count = circles.length;
        }

        void sort() { Arrays.sort(circles, Comparator.comparingDouble(Circle::radius)); }
        Circle smallest() { return circles[0]; }
        Circle largest() { return circles[count - 1]; }
    }

    record Employee(String fullname, double salary) {}

    static final class Report {
        static void generateReport(Employee[] employees) {
            for (Employee employee : employees) {
                System.out.printf(Locale.ROOT, "%-20s %12.2f%n", employee.fullname(), employee.salary());
            }
        }
    }

    enum Currency {
        RUB(1), USD(100), EUR(110);
        final int rublesPerUnit;
        Currency(int rublesPerUnit) { this.rublesPerUnit = rublesPerUnit; }
    }

    private static void evenNumbers(Scanner input, Random random) {
        int size = 0;
        while (size <= 0 && input.hasNext()) {
            if (input.hasNextInt()) size = input.nextInt();
            else input.next();
            if (size <= 0) System.out.println("Повторите ввод положительного размера:");
        }
        if (size <= 0) return;
        int[] numbers = random.ints(size, 0, size + 1).toArray();
        System.out.println(Arrays.toString(numbers));
        System.out.println(Arrays.toString(Arrays.stream(numbers).filter(n -> n % 2 == 0).toArray()));
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random random = new Random();
        switch (args.length == 0 ? "circles" : args[0]) {
            case "circles" -> {
                Tester tester = new Tester(new Circle(new Point(0, 1), 1 + random.nextDouble()),
                        new Circle(new Point(2, 3), 2 + random.nextDouble()));
                tester.sort();
                System.out.println(tester.smallest());
                System.out.println(tester.largest());
            }
            case "even" -> evenNumbers(input, random);
            case "store" -> {
                System.out.println("Количество товаров по 500 рублей и валюта (RUB, USD, EUR):");
                int units = input.nextInt();
                if (units < 0) throw new IllegalArgumentException("Отрицательное количество");
                Currency currency = Currency.valueOf(input.next().toUpperCase(Locale.ROOT));
                System.out.printf(Locale.ROOT, "%.2f %s%n", units * 500.0 / currency.rublesPerUnit, currency);
            }
            case "report" -> Report.generateReport(new Employee[]{
                    new Employee("Сотрудник А", 50000), new Employee("Сотрудник Б", 62345.5)});
            default -> throw new IllegalArgumentException("circles, even, store или report");
        }
    }
}
