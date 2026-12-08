package ru.mirea.task4.part1;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

public final class Exercises {
    static final class Phone {
        private final String number;
        private final String model;
        private double weight;

        Phone() { this("000", "Demo"); }
        Phone(String number, String model) {
            this.number = number;
            this.model = model;
        }
        Phone(String number, String model, double weight) {
            this(number, model);
            this.weight = weight;
        }

        String getNumber() { return number; }
        void receiveCall(String name) { System.out.println("Звонит " + name); }
        void receiveCall(String name, String callerNumber) {
            receiveCall(name);
            System.out.println(callerNumber);
        }
        void sendMessage(String... numbers) { Arrays.stream(numbers).forEach(System.out::println); }
        @Override public String toString() { return number + " " + model + " " + weight; }
    }

    static final class Person {
        private final String fullName;
        private final int age;
        Person() { this("Демо", 0); }
        Person(String fullName, int age) { this.fullName = fullName; this.age = age; }
        void move() { System.out.println(fullName + " идёт"); }
        void talk() { System.out.println(fullName + " говорит, возраст " + age); }
    }

    static final class Matrix {
        private final double[][] data;
        private final int rows;
        private final int columns;

        Matrix(double[][] values) {
            if (values.length == 0 || values[0].length == 0) {
                throw new IllegalArgumentException("Пустая матрица");
            }
            rows = values.length;
            columns = values[0].length;
            data = new double[rows][];
            for (int row = 0; row < rows; row++) {
                if (values[row].length != columns) {
                    throw new IllegalArgumentException("Разная длина строк");
                }
                data[row] = values[row].clone();
            }
        }
        Matrix add(Matrix other) {
            if (rows != other.rows || columns != other.columns) {
                throw new IllegalArgumentException("Размеры различаются");
            }
            double[][] sum = new double[rows][columns];
            for (int r = 0; r < rows; r++) {
                for (int c = 0; c < columns; c++) {
                    sum[r][c] = data[r][c] + other.data[r][c];
                }
            }
            return new Matrix(sum);
        }
        Matrix scale(double factor) {
            double[][] product = new double[rows][columns];
            for (int r = 0; r < rows; r++) {
                for (int c = 0; c < columns; c++) {
                    product[r][c] = data[r][c] * factor;
                }
            }
            return new Matrix(product);
        }
        void print() { Arrays.stream(data).map(Arrays::toString).forEach(System.out::println); }
    }

    record Book(String title, String author) {}

    record Reader(String fullName, int id, String faculty, LocalDate birthDate, String phone) {
        void takeBook() { takeBook(1); }
        void returnBook() { returnBook(1); }
        void takeBook(int count) { printCount("взял", count); }
        void returnBook(int count) { printCount("вернул", count); }
        void takeBook(String... titles) { printTitles("взял", titles); }
        void returnBook(String... titles) { printTitles("вернул", titles); }
        void takeBook(Book... books) { takeBook(titles(books)); }
        void returnBook(Book... books) { returnBook(titles(books)); }
        private static String[] titles(Book[] books) {
            return Arrays.stream(books).map(Book::title).toArray(String[]::new);
        }
        private void printCount(String action, int count) {
            System.out.printf("%s %s книг: %d%n", fullName, action, count);
        }
        private void printTitles(String action, String[] titles) {
            System.out.printf("%s %s книги: %s%n", fullName, action, String.join(", ", titles));
        }
    }

    static class Employer {
        final String firstName;
        final String lastName;
        private final double income;

        Employer(String firstName, String lastName, double income) {
            this.firstName = firstName;
            this.lastName = lastName;
            this.income = income;
        }
        double getIncome() { return income; }
        double annualIncome() { return 12 * getIncome(); }
    }

    static final class Manager extends Employer {
        private final double averageSum;

        Manager(String firstName, String lastName, double income, double averageSum) {
            super(firstName, lastName, income);
            this.averageSum = averageSum;
        }
        @Override double getIncome() { return super.getIncome() + averageSum; }
    }

    abstract static class Learner {
        private final String name;
        Learner(String name) { this.name = name; }
        String name() { return name; }
    }
    static final class SchoolPupil extends Learner { SchoolPupil(String name) { super(name); } }
    static final class Student extends Learner { Student(String name) { super(name); } }

    abstract static class Furniture {
        final String name;
        final int price;
        Furniture(String name, int price) { this.name = name; this.price = price; }
    }
    static final class Chair extends Furniture { Chair(int price) { super("Стул", price); } }
    static final class Table extends Furniture { Table(int price) { super("Стол", price); } }

    static final class FurnitureShop {
        private final List<Furniture> catalog;
        FurnitureShop(Furniture... products) { catalog = List.of(products); }
        int totalPrice() { return catalog.stream().mapToInt(product -> product.price).sum(); }
        void print() { catalog.forEach(product -> System.out.println(product.name + ": " + product.price)); }
    }

    abstract static class Vehicle {
        private final double speed;
        private final double passengerRate;
        private final double cargoRate;

        Vehicle(double speed, double passengerRate, double cargoRate) {
            this.speed = speed;
            this.passengerRate = passengerRate;
            this.cargoRate = cargoRate;
        }
        double hours(double km) { return km / speed; }
        double passengerCost(double km, int people) { return km * people * passengerRate; }
        double cargoCost(double km, double tons) { return km * tons * cargoRate; }
    }
    static final class Car extends Vehicle { Car() { super(80, 2, 10); } }
    static final class Plane extends Vehicle { Plane() { super(800, 6, 40); } }
    static final class Train extends Vehicle { Train() { super(120, 1, 5); } }
    static final class Ship extends Vehicle { Ship() { super(40, 0.8, 3); } }

    public static void main(String[] args) {
        Phone[] phones = {new Phone(), new Phone("001", "A"), new Phone("002", "B", 0.18)};
        for (Phone phone : phones) {
            System.out.println(phone);
            System.out.println(phone.getNumber());
            phone.receiveCall("Демо");
        }
        phones[0].receiveCall("Демо", "003");
        phones[1].sendMessage("001", "002");
        for (Person person : List.of(new Person(), new Person("Демо А", 19))) {
            person.move();
            person.talk();
        }

        Matrix matrix = new Matrix(new double[][]{{1, 2}, {3, 4}});
        matrix.add(matrix).scale(2).print();

        Reader[] readers = {
                new Reader("Читатель А", 1, "Демо", LocalDate.of(2000, 1, 1), "001"),
                new Reader("Читатель Б", 2, "Демо", LocalDate.of(2001, 1, 1), "002")
        };
        Book book = new Book("Словарь", "Демо");
        for (Reader reader : readers) {
            reader.takeBook(2);
            reader.returnBook(2);
            reader.takeBook(book);
            reader.returnBook(book);
            reader.takeBook("Справочник");
            reader.returnBook("Справочник");
        }

        Employer manager = new Manager("Демо", "Б", 100, 25);
        for (Employer employer : List.of(new Employer("Демо", "А", 100), manager)) {
            System.out.println(employer.getIncome() + " / " + employer.annualIncome());
        }
        List<Learner> learners = List.of(new Student("Студент А"), new SchoolPupil("Школьник А"));
        learners.stream().filter(Student.class::isInstance).map(Learner::name).forEach(System.out::println);
        learners.stream().filter(SchoolPupil.class::isInstance).map(Learner::name).forEach(System.out::println);

        FurnitureShop shop = new FurnitureShop(new Chair(20), new Table(30));
        shop.print();
        System.out.println("Итого: " + shop.totalPrice());
        for (Vehicle transport : List.of(new Car(), new Plane(), new Train(), new Ship())) {
            System.out.printf(Locale.ROOT, "%s: %.2f ч, %.2f за пассажиров, %.2f за груз%n",
                    transport.getClass().getSimpleName(), transport.hours(800),
                    transport.passengerCost(800, 2), transport.cargoCost(800, 0.5));
        }
    }
}
