package ru.mirea.task20;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public final class Main {
    public static class Animal {}

    public static final class Dog extends Animal implements Serializable {
        private static final long serialVersionUID = 1L;
    }

    public record Triple<T extends Comparable<? super T>, V extends Animal & Serializable, K>(
            T first, V second, K third) {
        public void printTypes() {
            System.out.println(first.getClass().getName());
            System.out.println(second.getClass().getName());
            System.out.println(third.getClass().getName());
        }
    }

    public static final class MinMax<T extends Comparable<? super T>> {
        private final T[] values;

        public MinMax(T[] values) {
            if (values.length == 0) {
                throw new IllegalArgumentException("Array is empty");
            }
            this.values = values.clone();
        }

        public T min() {
            T result = values[0];
            for (T value : values) {
                if (value.compareTo(result) < 0) {
                    result = value;
                }
            }
            return result;
        }

        public T max() {
            T result = values[0];
            for (T value : values) {
                if (value.compareTo(result) > 0) {
                    result = value;
                }
            }
            return result;
        }
    }

    public static final class Calculator {
        public static <A extends Number, B extends Number> double sum(A left, B right) {
            return left.doubleValue() + right.doubleValue();
        }

        public static <A extends Number, B extends Number> double multiply(A left, B right) {
            return left.doubleValue() * right.doubleValue();
        }

        public static <A extends Number, B extends Number> double divide(A left, B right) {
            double divisor = right.doubleValue();
            if (divisor == 0) {
                throw new ArithmeticException("Division by zero");
            }
            return left.doubleValue() / divisor;
        }

        public static <A extends Number, B extends Number> double subtraction(A left, B right) {
            return left.doubleValue() - right.doubleValue();
        }
    }

    public static final class Matrix<T extends Number> {
        private final List<List<T>> values;
        private final int rows;
        private final int columns;

        public Matrix(List<? extends List<? extends T>> data) {
            if (data.isEmpty() || data.get(0).isEmpty()) {
                throw new IllegalArgumentException("Matrix must be nonempty");
            }
            rows = data.size();
            columns = data.get(0).size();
            List<List<T>> copy = new ArrayList<>();
            for (List<? extends T> row : data) {
                if (row.size() != columns) {
                    throw new IllegalArgumentException("Matrix must be rectangular");
                }
                copy.add(List.copyOf(row));
            }
            values = List.copyOf(copy);
        }

        public T get(int row, int column) {
            return values.get(row).get(column);
        }

        public Matrix<Double> add(Matrix<?> other) {
            if (rows != other.rows || columns != other.columns) {
                throw new IllegalArgumentException("Addition requires equal dimensions");
            }
            return generate(rows, columns, (r, c) -> get(r, c).doubleValue() + other.get(r, c).doubleValue());
        }

        public Matrix<Double> scale(Number factor) {
            return generate(rows, columns, (r, c) -> get(r, c).doubleValue() * factor.doubleValue());
        }

        public Matrix<Double> multiply(Matrix<?> other) {
            if (columns != other.rows) {
                throw new IllegalArgumentException("Incompatible dimensions");
            }
            return generate(rows, other.columns, (r, c) -> {
                double total = 0;
                for (int k = 0; k < columns; k++) {
                    total += get(r, k).doubleValue() * other.get(k, c).doubleValue();
                }
                return total;
            });
        }

        private interface Cell {
            double value(int row, int column);
        }

        private static Matrix<Double> generate(int rows, int columns, Cell cell) {
            List<List<Double>> result = new ArrayList<>();
            for (int r = 0; r < rows; r++) {
                List<Double> row = new ArrayList<>();
                for (int c = 0; c < columns; c++) {
                    row.add(cell.value(r, c));
                }
                result.add(row);
            }
            return new Matrix<>(result);
        }

        @Override
        public String toString() {
            return values.toString();
        }
    }

    public static void main(String[] args) {
        new Triple<>(42, new Dog(), "Java").printTypes();
        MinMax<Integer> range = new MinMax<>(new Integer[]{7, 2, 5});
        System.out.println(range.min() + " " + range.max());
        System.out.println(List.of(Calculator.sum(6, 2.5), Calculator.multiply(6, 2.5),
                Calculator.divide(6, 2.5), Calculator.subtraction(6, 2.5)));
        Matrix<Integer> a = new Matrix<>(List.of(List.of(1, 2), List.of(3, 4)));
        Matrix<Long> b = new Matrix<>(List.of(List.of(2L, 0L), List.of(1L, 2L)));
        System.out.println(a.add(b));
        System.out.println(a.scale(2));
        System.out.println(a.multiply(b));
    }
}
