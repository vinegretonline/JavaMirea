package ru.mirea.task17;

import java.util.Scanner;

public final class Main {
    private enum Kind { SINGLE, DOUBLE, CIRCULAR }

    private static final class Student {
        final String name;
        final int age;
        Student next;
        Student previous;

        Student(String name, int age) {
            this.name = name;
            this.age = age;
        }

        static Student read(Scanner input) {
            System.out.println("Имя:");
            String name = input.nextLine().trim();
            System.out.println("Возраст:");
            int age = Integer.parseInt(input.nextLine().trim());
            if (name.isEmpty() || age < 0) {
                throw new IllegalArgumentException("Неверное имя или возраст.");
            }
            return new Student(name, age);
        }

        void print(int index) {
            System.out.printf("%d. %s, %d%n", index, name, age);
        }
    }

    private static final class Directory {
        private final Kind kind;
        private Student first;
        private Student last;
        private int size;

        Directory(Kind kind) {
            this.kind = kind;
        }

        boolean isEmpty() {
            return size == 0;
        }

        void add(Student student) {
            if (isEmpty()) {
                first = student;
            } else {
                last.next = student;
                if (kind == Kind.DOUBLE) {
                    student.previous = last;
                }
            }
            last = student;
            size++;
            closeRing();
        }

        boolean remove(int index) {
            if (index < 1 || index > size) {
                return false;
            }
            Student before = null;
            Student removed = first;
            for (int position = 1; position < index; position++) {
                before = removed;
                removed = removed.next;
            }
            if (size == 1) {
                clear();
                return true;
            }
            if (removed == first) {
                first = removed.next;
            } else {
                before.next = removed.next;
            }
            if (removed == last) {
                last = before;
            } else if (kind == Kind.DOUBLE) {
                removed.next.previous = before;
            }
            size--;
            closeRing();
            return true;
        }

        private void closeRing() {
            if (kind == Kind.CIRCULAR) {
                last.next = first;
            }
        }

        void print() {
            if (isEmpty()) {
                System.out.println("Список пуст.");
                return;
            }
            Student student = first;
            for (int index = 1; index <= size; index++) {
                student.print(index);
                student = student.next;
            }
        }

        void clear() {
            first = null;
            last = null;
            size = 0;
        }
    }

    public static void main(String[] args) {
        Kind kind;
        try {
            kind = args.length == 0 ? Kind.SINGLE : Kind.valueOf(args[0]);
        } catch (IllegalArgumentException invalid) {
            System.out.println("Тип списка: SINGLE, DOUBLE или CIRCULAR.");
            return;
        }
        Directory directory = new Directory(kind);
        Scanner input = new Scanner(System.in);
        while (input.hasNextLine()) {
            System.out.println("1 — добавить, 2 — удалить, 3 — показать, 4 — очистить, 5 — проверить пустоту, 0 — выход");
            String command = input.nextLine().trim();
            try {
                switch (command) {
                    case "0" -> { return; }
                    case "1" -> directory.add(Student.read(input));
                    case "2" -> {
                        System.out.println("Номер записи:");
                        if (!directory.remove(Integer.parseInt(input.nextLine().trim()))) {
                            System.out.println("Запись не найдена.");
                        }
                    }
                    case "3" -> directory.print();
                    case "4" -> directory.clear();
                    case "5" -> System.out.println(directory.isEmpty() ? "Список пуст." : "Список не пуст.");
                    default -> System.out.println("Неизвестная команда.");
                }
            } catch (IllegalArgumentException invalid) {
                System.out.println("Ошибка ввода.");
            } catch (java.util.NoSuchElementException eof) {
                return;
            }
        }
    }
}
