package ru.mirea.task28;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class RealHashTable<V> {
    private record Entry<V>(double key, V value) {}
    private final List<List<Entry<V>>> buckets;

    public RealHashTable(int capacity) {
        if (capacity < 1) throw new IllegalArgumentException("capacity must be positive");
        buckets = new ArrayList<>(capacity);
        for (int i = 0; i < capacity; i++) buckets.add(new ArrayList<>());
    }

    private List<Entry<V>> bucket(double key) {
        if (!Double.isFinite(key)) throw new IllegalArgumentException("key must be finite");
        double normalized = key == 0.0 ? 0.0 : key;
        return buckets.get(Math.floorMod(Double.hashCode(normalized), buckets.size()));
    }

    public void put(double key, V value) {
        List<Entry<V>> entries = bucket(key);
        Objects.requireNonNull(value);
        entries.removeIf(entry -> entry.key() == key);
        entries.add(new Entry<>(key, value));
    }

    public V get(double key) {
        for (Entry<V> entry : bucket(key)) {
            if (entry.key() == key) return entry.value();
        }
        return null;
    }
}
