package ru.mirea.task10.opt3;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import ru.mirea.task10.opt2.Student;

public final class MergeStudents {
    private static final Comparator<Student> ORDER = Comparator.comparingDouble(Student::getGpa).reversed()
            .thenComparing(Student::getSurname).thenComparing(Student::getName);

    public static List<Student> combine(List<Student> first, List<Student> second) {
        List<Student> left = first.stream().sorted(ORDER).toList();
        List<Student> right = second.stream().sorted(ORDER).toList();
        List<Student> result = new ArrayList<>(left.size() + right.size());
        int i = 0;
        int j = 0;
        while (i < left.size() && j < right.size()) {
            if (ORDER.compare(left.get(i), right.get(j)) <= 0) {
                result.add(left.get(i++));
            } else {
                result.add(right.get(j++));
            }
        }
        result.addAll(left.subList(i, left.size()));
        result.addAll(right.subList(j, right.size()));
        return result;
    }

    public static void main(String[] args) {
        Student a = new Student("А", "Демо", "ИТ", 2, "Демо-1", 4.0);
        Student b = new Student("Б", "Демо", "ИТ", 2, "Демо-2", 4.8);
        Student c = new Student("В", "Демо", "ИТ", 2, "Демо-2", 4.0);
        combine(List.of(a), List.of(c, b)).forEach(System.out::println);
    }
}
