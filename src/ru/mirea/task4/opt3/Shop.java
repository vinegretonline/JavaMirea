package ru.mirea.task4.opt3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public final class Shop {
    enum Catalog { BOOKS, OFFICE }

    enum Product {
        BOOK(Catalog.BOOKS, 450), PEN(Catalog.OFFICE, 80), NOTEBOOK(Catalog.OFFICE, 150);
        final Catalog catalog;
        final int price;
        Product(Catalog catalog, int price) { this.catalog = catalog; this.price = price; }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        if (!input.hasNext() || !"demo".equals(input.next())
                || !input.hasNext() || !"training-only".equals(input.next())) {
            System.out.println("Вход отклонён.");
            return;
        }
        List<Product> cart = new ArrayList<>();
        System.out.println("Вход выполнен. Команды: catalogs, show <каталог>, add <товар>, buy, exit");
        while (input.hasNext()) {
            try {
                switch (input.next()) {
                    case "catalogs" -> System.out.println(Arrays.toString(Catalog.values()));
                    case "show" -> {
                        if (!input.hasNext()) return;
                        Catalog catalog = Catalog.valueOf(input.next());
                        for (Product item : Product.values()) {
                            if (item.catalog == catalog) System.out.println(item + " " + item.price);
                        }
                    }
                    case "add" -> {
                        if (!input.hasNext()) return;
                        cart.add(Product.valueOf(input.next()));
                    }
                    case "buy" -> {
                        System.out.println("К оплате: " + cart.stream().mapToInt(item -> item.price).sum());
                        cart.clear();
                    }
                    case "exit" -> { return; }
                    default -> System.out.println("Неизвестная команда.");
                }
            } catch (IllegalArgumentException invalid) {
                System.out.println("Неизвестный товар или каталог.");
            }
        }
    }
}
