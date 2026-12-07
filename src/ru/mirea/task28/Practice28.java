package ru.mirea.task28;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

public final class Practice28 {
    public static TreeSet<String> toTreeSet(HashSet<String> source) {
        return new TreeSet<>(source);
    }

    public static HashMap<String, String> createMap() {
        return new HashMap<>(Map.of(
            "Иванов", "Анна", "Петров", "Анна", "Сидоров", "Олег",
            "Кузнецов", "Олег", "Орлов", "Олег", "Ким", "Ирина",
            "Ли", "Борис", "Смирнов", "Денис", "Волков", "Лев", "Морозов", "Нина"));
    }

    public static int getSameFirstNameCount(Map<String, String> people, String name) {
        return (int) people.values().stream().filter(name::equals).count();
    }

    public static int getSameLastNameCount(Map<String, String> people, String surname) {
        return people.containsKey(surname) ? 1 : 0;
    }

    public static void main(String[] args) {
        assert toTreeSet(new HashSet<>(Set.of("z", "b", "a"))).first().equals("a");
        var people = createMap();
        assert people.size() == 10;
        assert getSameFirstNameCount(people, "Олег") == 3;
        assert getSameFirstNameCount(people, "Нет") == 0;
        assert getSameLastNameCount(people, "Ким") == 1;
        assert getSameLastNameCount(people, "Нет") == 0;

        RealHashTable<String> table = new RealHashTable<>(2);
        table.put(-2.75, "negative");
        table.put(1.25, "positive");
        table.put(0.0, "zero");
        assert table.get(-2.75).equals("negative");
        assert table.get(1.25).equals("positive");
        assert table.get(-0.0).equals("zero");
        table.put(1.25, "updated");
        assert table.get(1.25).equals("updated");
        assert table.get(3.5) == null;
    }
}
