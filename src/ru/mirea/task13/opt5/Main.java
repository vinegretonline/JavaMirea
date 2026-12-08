package ru.mirea.task13.opt5;

public class Main {
    public static void main(String[] args) {
        String[] numbers = {"+12025550101", "+12025550102", "80000000000", "12345"};
        for (String number : numbers) {
            try {
                System.out.println(number + " -> " + PhoneNumber.format(number));
            } catch (IllegalArgumentException e) {
                System.out.println(number + " -> ошибка: " + e.getMessage());
            }
        }
    }
}
