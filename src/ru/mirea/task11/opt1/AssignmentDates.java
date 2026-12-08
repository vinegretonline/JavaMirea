package ru.mirea.task11.opt1;

import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public final class AssignmentDates {
    public static void main(String[] args) {
        if (args.length != 0 && args.length != 2) {
            System.err.println("Укажите фамилию и дату в кавычках либо запустите без аргументов.");
            return;
        }
        String developer;
        String received;
        if (args.length == 2) {
            developer = args[0];
            received = args[1];
        } else {
            Scanner input = new Scanner(System.in);
            System.out.println("Фамилия разработчика:");
            if (!input.hasNextLine()) return;
            developer = input.nextLine();
            System.out.println("Получено (дд.мм.гггг чч:мм):");
            if (!input.hasNextLine()) return;
            received = input.nextLine();
        }
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd.MM.yyyy HH:mm");
        dateFormat.setLenient(false);
        ParsePosition pos = new ParsePosition(0);
        Date date = dateFormat.parse(received, pos);
        if (developer.isBlank() || date == null || !dateFormat.format(date).equals(received)) {
            System.err.println("Требуются фамилия и корректная дата в формате дд.мм.гггг чч:мм.");
            return;
        }
        System.out.println("Разработчик: " + developer);
        System.out.println("Задание получено: " + dateFormat.format(date));
        System.out.println("Время запуска: " + dateFormat.format(new Date()));
    }
}
