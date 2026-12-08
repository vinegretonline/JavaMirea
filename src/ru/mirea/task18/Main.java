package ru.mirea.task18;

import java.util.Scanner;

public final class Main {
    private static void division(String input) {
        try {
            System.out.println(2 / Integer.parseInt(input));
        } catch (NumberFormatException invalid) {
            System.out.println("Требуется целое число.");
        } catch (ArithmeticException zero) {
            System.out.println("Деление на ноль.");
        } finally {
            System.out.println("finally");
        }
    }

    private static String details(String key) {
        if (key == null) {
            throw new NullPointerException("Ключ отсутствует.");
        }
        return "data for " + key;
    }

    private static void printMessage(String key) {
        System.out.println(details(key));
    }

    private static final class EmptyKey extends Exception {
        EmptyKey() {
            super("Ключ пуст.");
        }
    }

    private static void printDetails(String key) throws EmptyKey {
        if (key.isEmpty()) {
            throw new EmptyKey();
        }
        printMessage(key);
    }

    private static void getKey(Scanner input) {
        while (input.hasNextLine()) {
            try {
                printDetails(input.nextLine().trim());
                return;
            } catch (EmptyKey invalid) {
                System.out.println(invalid.getMessage() + " Повторите ввод.");
            }
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        division("0");
        if (input.hasNextLine()) {
            String value = input.nextLine().trim();
            division(value);
            try {
                System.out.println(2 / Integer.parseInt(value));
            } catch (Exception problem) {
                System.out.println(problem.getClass().getSimpleName());
            }
        }
        printMessage("demo");
        try {
            printMessage(null);
        } catch (NullPointerException missing) {
            System.out.println(missing.getMessage());
        }
        getKey(input);
    }
}
