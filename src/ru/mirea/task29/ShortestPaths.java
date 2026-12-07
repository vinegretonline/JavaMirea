package ru.mirea.task29;

import java.util.Scanner;

public final class ShortestPaths {
    private static final int INF = 1_000_000_000;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int size = input.nextInt();
        int[][] distances = new int[size][size];
        for (int row = 0; row < size; row++) {
            for (int column = 0; column < size; column++) {
                int weight = input.nextInt();
                distances[row][column] = weight == 0 ? INF : weight;
            }
        }

        for (int middle = 0; middle < size; middle++) {
            for (int source = 0; source < size; source++) {
                for (int target = 0; target < size; target++) {
                    distances[source][target] = Math.min(distances[source][target],
                            distances[source][middle] + distances[middle][target]);
                }
            }
        }

        for (int[] row : distances) {
            StringBuilder line = new StringBuilder();
            for (int distance : row) {
                if (line.length() > 0) {
                    line.append(' ');
                }
                line.append(distance == INF ? 0 : distance);
            }
            System.out.println(line);
        }
    }
}
