package ru.mirea.task9.opt3;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public final class Main {
    public record Student(int id, String name, double grade) {}

    private static final Comparator<Student> ORDER =
            Comparator.comparingDouble(Student::grade).reversed().thenComparingInt(Student::id);

    public static List<Student> mergeStudents(List<Student> first, List<Student> second) {
        List<Student> joined = new ArrayList<>(first);
        joined.addAll(second);
        return mergeSort(joined);
    }

    private static List<Student> mergeSort(List<Student> students) {
        if (students.size() <= 1) {
            return students;
        }
        int middle = students.size() / 2;
        List<Student> left = mergeSort(students.subList(0, middle));
        List<Student> right = mergeSort(students.subList(middle, students.size()));
        List<Student> sorted = new ArrayList<>(students.size());
        int i = 0;
        int j = 0;
        while (i < left.size() && j < right.size()) {
            if (ORDER.compare(left.get(i), right.get(j)) <= 0) {
                sorted.add(left.get(i++));
            } else {
                sorted.add(right.get(j++));
            }
        }
        sorted.addAll(left.subList(i, left.size()));
        sorted.addAll(right.subList(j, right.size()));
        return sorted;
    }

    public static void main(String[] args) {
        List<Student> first = List.of(new Student(40, "Студент А", 4.1), new Student(20, "Студент Б", 4.8));
        List<Student> second = List.of(new Student(30, "Студент В", 3.6), new Student(10, "Студент Г", 4.8));
        mergeStudents(first, second).forEach(System.out::println);
    }
}
