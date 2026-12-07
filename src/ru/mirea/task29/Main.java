package ru.mirea.task29;

import java.util.Scanner;

public final class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int cities = input.nextInt();
        int roads = 0;
        for (int row = 0; row < cities; row++) {
            for (int column = 0; column < cities; column++) {
                int connected = input.nextInt();
                if (column > row && connected == 1) {
                    roads++;
                }
            }
        }
        System.out.println(roads);
    }
}
