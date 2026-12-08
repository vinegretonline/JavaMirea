package ru.mirea.task13.opt3;

public class Main {
    public static void main(String[] args) {
        for (int i = 1; i <= 4; i++) {
            String tail = " " + i + ", , " + (i + 1);
            System.out.println(Address.parseBySplit(" Страна А, Регион Б, Город В, Улица Г," + tail));
            System.out.println(Address.parseByTokenizer(" Страна А; Регион Б. Город В, Улица Г;" + tail));
        }
    }
}
