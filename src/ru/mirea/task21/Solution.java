package ru.mirea.task21;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

public final class Solution {
    public static final class ArrayBox<T> {
        private final T[] values;

        public ArrayBox(T[] values) {
            this.values = values.clone();
        }

        public T get(int index) {
            return values[index];
        }
    }

    public static <T> List<T> toList(T[] array) {
        return new ArrayList<>(Arrays.asList(array));
    }

    public static List<Path> directoryContents(Path directory) throws IOException {
        try (var entries = Files.list(directory)) {
            return entries.sorted().toList();
        }
    }

    @SafeVarargs
    public static <T> ArrayList<T> newArrayList(T... values) {
        ArrayList<T> list = new ArrayList<>(values.length);
        for (T value : values) {
            list.add(value);
        }
        return list;
    }

    @SafeVarargs
    public static <T> HashSet<T> newHashSet(T... values) {
        HashSet<T> set = new HashSet<>();
        for (T value : values) {
            set.add(value);
        }
        return set;
    }

    @SafeVarargs
    public static <K, V> HashMap<K, V> newHashMap(Map.Entry<K, V>... entries) {
        HashMap<K, V> map = new HashMap<>();
        for (Map.Entry<K, V> entry : entries) {
            map.put(entry.getKey(), entry.getValue());
        }
        return map;
    }

    public static void main(String[] args) throws IOException {
        Integer[] values = {1, 2, 3};
        System.out.println(toList(values));
        System.out.println(new ArrayBox<>(new Long[]{10L, 20L}).get(1));
        Path directory = Path.of(args.length == 0 ? "." : args[0]);
        directoryContents(directory).stream().limit(5).forEach(System.out::println);
        System.out.println(newArrayList("a", "b"));
        System.out.println(newHashSet(4, 4).size());
        System.out.println(newHashMap(Map.entry("answer", 42)).get("answer"));
    }
}
