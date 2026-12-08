package ru.mirea.task19;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

public final class Main {
    static final class InvalidInn extends Exception {
        InvalidInn() {
            super("Недействительный ИНН физического лица.");
        }
    }

    static void checkInn(String inn) throws InvalidInn {
        if (!inn.matches("[0-9]{12}") || inn.chars().allMatch(digit -> digit == '0')
                || digit(inn, new int[]{7,2,4,10,3,5,9,4,6,8}) != inn.charAt(10) - '0'
                || digit(inn, new int[]{3,7,2,4,10,3,5,9,4,6,8}) != inn.charAt(11) - '0') {
            throw new InvalidInn();
        }
    }

    private static int digit(String inn, int[] weights) {
        int sum = 0;
        for (int i = 0; i < weights.length; i++) {
            sum += (inn.charAt(i) - '0') * weights[i];
        }
        return sum % 11 % 10;
    }

    interface Student {
        String fullName();
        double gpa();
    }

    record LabClassStudent(String fullName, double gpa) implements Student {}

    static final class StudentNotFound extends Exception {
        StudentNotFound(String name) {
            super("Студент не найден: " + name);
        }
    }

    static final class LabClass {
        private final Student[] students;

        LabClass(Student[] students) {
            this.students = students.clone();
        }

        Student[] sorted() {
            Student[] result = students.clone();
            Arrays.sort(result, Comparator.comparingDouble(Student::gpa).reversed());
            return result;
        }

        Student find(String name) throws StudentNotFound {
            for (Student student : students) {
                if (student.fullName().equalsIgnoreCase(name.trim())) {
                    return student;
                }
            }
            throw new StudentNotFound(name);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("1 — покупка, 2 — сортировка студентов, 3 — поиск студента.");
        if (!input.hasNextLine()) {
            return;
        }
        LabClass group = new LabClass(new Student[]{
                new LabClassStudent("Демо А", 4.1), new LabClassStudent("Демо Б", 4.8)});
        try {
            switch (input.nextLine().trim()) {
                case "1" -> {
                    System.out.println("ФИО:");
                    String name = input.nextLine().trim();
                    if (name.isEmpty()) {
                        System.out.println("Требуется ФИО.");
                        return;
                    }
                    System.out.println("ИНН:");
                    checkInn(input.nextLine().trim());
                    System.out.println("Формат и контрольные цифры верны.");
                }
                case "2" -> Arrays.stream(group.sorted()).forEach(System.out::println);
                case "3" -> {
                    System.out.println("ФИО для поиска:");
                    System.out.println(group.find(input.nextLine()));
                }
                default -> System.out.println("Неизвестная команда.");
            }
        } catch (InvalidInn | StudentNotFound problem) {
            System.out.println(problem.getMessage());
        }
    }
}
