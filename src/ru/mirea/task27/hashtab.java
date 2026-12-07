package ru.mirea.task27;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.PriorityQueue;

public final class hashtab<K, V> {
    private record Entry<K, V>(K key, V value) {}
    private final List<List<Entry<K, V>>> buckets;

    private hashtab(int capacity) {
        if (capacity < 1) throw new IllegalArgumentException("capacity must be positive");
        buckets = new ArrayList<>(capacity);
        for (int i = 0; i < capacity; i++) buckets.add(new ArrayList<>());
    }

    public static <K, V> hashtab<K, V> hashtabInit(int capacity) {
        return new hashtab<>(capacity);
    }

    public int hashtabHash(K key) {
        return Math.floorMod(Objects.requireNonNull(key).hashCode(), buckets.size());
    }

    public void hashtabAdd(K key, V value) {
        List<Entry<K, V>> bucket = buckets.get(hashtabHash(key));
        Objects.requireNonNull(value);
        bucket.removeIf(entry -> entry.key().equals(key));
        bucket.add(new Entry<>(key, value));
    }

    public V hashtabLookup(K key) {
        for (Entry<K, V> entry : buckets.get(hashtabHash(key))) {
            if (entry.key().equals(key)) return entry.value();
        }
        return null;
    }

    public boolean hashtabDelete(K key) {
        return buckets.get(hashtabHash(key)).removeIf(entry -> entry.key().equals(key));
    }

    public static void main(String[] args) {
        hashtab<String, Integer> dictionary = hashtabInit(4);
        for (int i = 0; i < 10; i++) dictionary.hashtabAdd("key" + i, i);
        for (int i = 0; i < 10; i++) {
            assert dictionary.hashtabLookup("key" + i).equals(i);
        }
        System.out.println("key4 = " + dictionary.hashtabLookup("key4"));
        boolean deleted = dictionary.hashtabDelete("key4");
        assert deleted && dictionary.hashtabLookup("key4") == null;
        assert !dictionary.hashtabDelete("key4");
        dictionary.hashtabAdd("key5", 50);
        assert dictionary.hashtabLookup("key5") == 50;
        System.out.println("Удаление key4: " + deleted);

        PriorityQueue<Integer> queue = new PriorityQueue<>(List.of(8, 2, 9, 1, 4, 3, 5, 0, 7, 6));
        for (int expected = 0; expected < 4; expected++) {
            int actual = queue.remove();
            assert actual == expected;
            System.out.println("Очередь: " + actual);
        }
    }
}
