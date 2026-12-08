package ru.mirea.task8;

import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public final class Main {
    private static void triangle(int remaining, int value, int repetitions) {
        if (remaining == 0) return;
        System.out.println(value);
        if (repetitions == 1) {
            triangle(remaining - 1, value + 1, value + 1);
        } else {
            triangle(remaining - 1, value, repetitions - 1);
        }
    }

    private static void range(int start, int end) {
        System.out.println(start);
        if (start != end) {
            range(start + Integer.compare(end, start), end);
        }
    }

    private record Counts(int remaining, int sum, int minimum) {}

    private static BigInteger countDigits(Counts state, Map<Counts, BigInteger> cache) {
        if (state.sum() < 0 || state.sum() > 9L * state.remaining()) return BigInteger.ZERO;
        if (state.remaining() == 0) return BigInteger.ONE;
        BigInteger cached = cache.get(state);
        if (cached != null) return cached;
        BigInteger total = BigInteger.ZERO;
        for (int digit = state.minimum(); digit <= Math.min(9, state.sum()); digit++) {
            total = total.add(countDigits(new Counts(state.remaining() - 1, state.sum() - digit, 0), cache));
        }
        cache.put(state, total);
        return total;
    }

    private static long digitSum(long num) {
        return num < 10 ? num : num % 10 + digitSum(num / 10);
    }

    private static boolean palindrome(String word, int left, int right) {
        return left >= right || word.charAt(left) == word.charAt(right)
                && palindrome(word, left + 1, right - 1);
    }

    private static BigInteger binomial(int n, int k) {
        if (k < 0 || k > n) return BigInteger.ZERO;
        if (k == 0) return BigInteger.ONE;
        return binomial(n - 1, k - 1).multiply(BigInteger.valueOf(n)).divide(BigInteger.valueOf(k));
    }

    private static BigInteger reverse(BigInteger num, BigInteger result) {
        if (num.signum() == 0) return result;
        BigInteger[] parts = num.divideAndRemainder(BigInteger.TEN);
        return reverse(parts[0], result.multiply(BigInteger.TEN).add(parts[1]));
    }

    private static void digits(long n, boolean forward) {
        if (!forward) System.out.println(n % 10);
        if (n >= 10) digits(n / 10, forward);
        if (forward) System.out.println(n % 10);
    }

    private record Maximum(int value, int count) {}

    private static final class Sequence {
        private final Scanner input;

        Sequence(Scanner input) { this.input = input; }

        int ones() {
            int value = input.nextInt();
            if (value == 0) {
                value = input.nextInt();
                if (value == 0) return 0;
            }
            return (value == 1 ? 1 : 0) + ones();
        }

        void oddValues() {
            int value = input.nextInt();
            if (value == 0) return;
            if (value % 2 != 0) System.out.println(value);
            oddValues();
        }

        void oddPositions() {
            int value = input.nextInt();
            if (value == 0) return;
            System.out.println(value);
            if (input.nextInt() != 0) oddPositions();
        }

        Maximum maximum() {
            int value = input.nextInt();
            if (value == 0) return new Maximum(0, 0);
            Maximum later = maximum();
            if (value > later.value()) return new Maximum(value, 1);
            if (value == later.value()) return new Maximum(value, later.count() + 1);
            return later;
        }
    }

    public static void main(String[] args) {
        if (args.length != 1) {
            System.err.println("Передайте номер упражнения отдельным аргументом.");
            return;
        }
        Scanner input = new Scanner(System.in);
        switch (Integer.parseInt(args[0])) {
            case 1 -> triangle(input.nextInt(), 1, 1);
            case 2 -> range(1, input.nextInt());
            case 3 -> range(input.nextInt(), input.nextInt());
            case 4 -> System.out.println(countDigits(new Counts(input.nextInt(), input.nextInt(), 1), new HashMap<>()));
            case 5 -> System.out.println(digitSum(input.nextLong()));
            case 8 -> {
                String word = input.next();
                System.out.println(palindrome(word, 0, word.length() - 1) ? "YES" : "NO");
            }
            case 9 -> {
                int zeros = input.nextInt();
                int slots = Math.addExact(input.nextInt(), 1);
                int choose = zeros >= 0 && zeros <= slots ? Math.min(zeros, slots - zeros) : -1;
                System.out.println(binomial(slots, choose));
            }
            case 10 -> System.out.println(reverse(input.nextBigInteger(), BigInteger.ZERO));
            case 11 -> System.out.println(new Sequence(input).ones());
            case 12 -> new Sequence(input).oddValues();
            case 13 -> new Sequence(input).oddPositions();
            case 14 -> digits(input.nextLong(), true);
            case 15 -> digits(input.nextLong(), false);
            case 16 -> System.out.println(new Sequence(input).maximum().count());
            case 17 -> System.out.println(new Sequence(input).maximum().value());
            default -> System.err.println("Упражнение отсутствует в этом комплекте.");
        }
    }
}
