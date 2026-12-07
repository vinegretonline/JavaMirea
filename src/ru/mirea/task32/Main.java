package ru.mirea.task32;

import java.util.Arrays;
import java.util.Scanner;

public final class Main {
    static void generate(int size) {
        if (size < 1) {
            throw new IllegalArgumentException("N must be positive");
        }

        int[] values = new int[size];
        int[] directions = new int[size + 1];
        Arrays.fill(directions, -1);
        for (int index = 0; index < size; index++) {
            values[index] = index + 1;
        }

        while (true) {
            System.out.println(Arrays.toString(values));
            int mobileIndex = -1;
            int mobileValue = 0;
            for (int index = 0; index < size; index++) {
                int value = values[index];
                int neighbor = index + directions[value];
                if (neighbor >= 0 && neighbor < size
                        && value > values[neighbor] && value > mobileValue) {
                    mobileIndex = index;
                    mobileValue = value;
                }
            }
            if (mobileIndex < 0) {
                return;
            }
            int neighbor = mobileIndex + directions[mobileValue];
            values[mobileIndex] = values[neighbor];
            values[neighbor] = mobileValue;
            for (int value = mobileValue + 1; value <= size; value++) {
                directions[value] = -directions[value];
            }
        }
    }

    public static void main(String[] args) {
        generate(new Scanner(System.in).nextInt());
    }
}
