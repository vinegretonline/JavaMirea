package ru.mirea.task31;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public final class Main {
    private static final class Node {
        final int key;
        final String record;
        final List<Node> children = new ArrayList<>();

        Node(int key, String record) {
            this.key = key;
            this.record = record;
        }

        Node(Node left, Node right) {
            this(0, null);
            children.add(left);
            children.add(right);
        }

        boolean isLeaf() {
            return record != null;
        }

        int minimum() {
            return isLeaf() ? key : children.get(0).minimum();
        }

        int childIndex(int value) {
            int index = 0;
            while (index + 1 < children.size() && value >= children.get(index + 1).minimum()) {
                index++;
            }
            return index;
        }

        String label() {
            if (isLeaf()) {
                return Integer.toString(key);
            }
            String last = children.size() == 3 ? Integer.toString(children.get(2).minimum()) : "–";
            return children.get(1).minimum() + " " + last;
        }
    }

    private Node root;

    private boolean contains(int key) {
        Node node = root;
        while (node != null && !node.isLeaf()) {
            node = node.children.get(node.childIndex(key));
        }
        return node != null && node.key == key;
    }

    private void add(Node leaf) {
        if (root == null) {
            root = leaf;
            return;
        }

        Node sibling = insert(root, leaf);
        if (sibling != null) {
            root = leaf.key < root.minimum() ? new Node(sibling, root) : new Node(root, sibling);
        }
    }

    private static Node insert(Node node, Node leaf) {
        if (node.isLeaf()) {
            return leaf;
        }
        int index = node.childIndex(leaf.key);
        Node child = node.children.get(index);
        Node extra = insert(child, leaf);
        if (extra != null) {
            node.children.add(extra.minimum() < child.minimum() ? index : index + 1, extra);
        }
        if (node.children.size() < 4) {
            return null;
        }
        Node left = node.children.remove(2);
        Node right = node.children.remove(2);
        return new Node(left, right);
    }

    private void remove(int key) {
        if (root.isLeaf()) {
            root = null;
            return;
        }
        delete(root, key);
        if (root.children.size() == 1) {
            root = root.children.get(0);
        }
    }

    private static void delete(Node node, int key) {
        int index = node.childIndex(key);
        Node child = node.children.get(index);
        if (child.isLeaf()) {
            node.children.remove(index);
            return;
        }
        delete(child, key);
        if (child.children.size() > 1) {
            return;
        }

        boolean siblingOnLeft = index > 0;
        int siblingIndex = siblingOnLeft ? index - 1 : index + 1;
        Node sibling = node.children.get(siblingIndex);
        if (sibling.children.size() == 3) {
            if (siblingOnLeft) {
                child.children.add(0, sibling.children.remove(2));
            } else {
                child.children.add(sibling.children.remove(0));
            }
        } else {
            if (siblingOnLeft) {
                sibling.children.add(child.children.get(0));
            } else {
                sibling.children.add(0, child.children.get(0));
            }
            node.children.remove(index);
        }
    }

    private record Visit(Node node, int level, boolean leaving) {}

    private void print(int order, boolean stackRequired) {
        if (root == null) {
            return;
        }
        if (order <= 2) {
            List<List<String>> levels = new ArrayList<>();
            if (stackRequired) {
                Deque<Visit> stack = new ArrayDeque<>();
                stack.push(new Visit(root, 1, false));
                while (!stack.isEmpty()) {
                    Visit visit = stack.pop();
                    addLevel(levels, visit.node(), visit.level());
                    pushChildren(stack, visit);
                }
            } else {
                collectLevels(root, 1, levels);
            }
            if (order == 1) {
                java.util.Collections.reverse(levels);
            }
            levels.forEach(level -> System.out.println(String.join(", ", level)));
            return;
        }

        boolean postOrder = order == 3 || order == 5;
        boolean showLevel = order >= 5;
        if (!stackRequired) {
            printRecursive(root, 1, postOrder, showLevel);
            return;
        }
        Deque<Visit> stack = new ArrayDeque<>();
        stack.push(new Visit(root, 1, false));
        while (!stack.isEmpty()) {
            Visit visit = stack.pop();
            if (visit.leaving()) {
                printLabel(visit.node(), visit.level(), showLevel);
                continue;
            }
            if (postOrder) {
                stack.push(new Visit(visit.node(), visit.level(), true));
            } else {
                printLabel(visit.node(), visit.level(), showLevel);
            }
            pushChildren(stack, visit);
        }
    }

    private static void pushChildren(Deque<Visit> stack, Visit parent) {
        List<Node> children = parent.node().children;
        for (int index = children.size() - 1; index >= 0; index--) {
            stack.push(new Visit(children.get(index), parent.level() + 1, false));
        }
    }

    private static void addLevel(List<List<String>> levels, Node node, int level) {
        if (levels.size() < level) {
            levels.add(new ArrayList<>());
        }
        levels.get(level - 1).add(node.label());
    }

    private static void collectLevels(Node node, int level, List<List<String>> levels) {
        addLevel(levels, node, level);
        for (Node child : node.children) {
            collectLevels(child, level + 1, levels);
        }
    }

    private static void printRecursive(Node node, int level, boolean postOrder, boolean showLevel) {
        if (!postOrder) {
            printLabel(node, level, showLevel);
        }
        for (Node child : node.children) {
            printRecursive(child, level + 1, postOrder, showLevel);
        }
        if (postOrder) {
            printLabel(node, level, showLevel);
        }
    }

    private static void printLabel(Node node, int level, boolean showLevel) {
        System.out.println(node.label() + (showLevel ? " (уровень " + level + ")" : ""));
    }

    private static void writeRecords(Node node, List<String> records) {
        if (node == null) {
            return;
        }
        if (node.isLeaf()) {
            records.add(node.record);
        } else {
            for (Node child : node.children) {
                writeRecords(child, records);
            }
        }
    }

    private static String promptRecord(Scanner input, int key) {
        String[] fields = {"Название процессора", "Тактовая частота", "Размер кеша",
                "Частота шины", "SPECint", "SPECfp"};
        List<String> values = new ArrayList<>();
        values.add(Integer.toString(key));
        for (String field : fields) {
            System.out.println(field + ":");
            values.add(input.nextLine().trim());
        }
        return String.join(", ", values);
    }

    public static void main(String[] args) throws IOException {
        if (args.length == 0) {
            args = new String[]{"5", "Р"};
        }
        if (args.length != 2 || !args[0].matches("[1-6]")
                || !args[1].toUpperCase(Locale.ROOT).matches("[РС]")) {
            System.out.println("Укажите подтверждённый вариант: число от 1 до 6 и букву Р или С.");
            return;
        }
        int order = Integer.parseInt(args[0]);
        boolean stackRequired = args[1].equalsIgnoreCase("С");
        Path file = Path.of("PROCS.TXT");
        Main tree = new Main();
        for (String record : Files.readAllLines(file)) {
            if (!record.isBlank()) {
                int key = Integer.parseInt(record.split(",", 2)[0].trim());
                if (!tree.contains(key)) {
                    tree.add(new Node(key, record));
                }
            }
        }

        Scanner input = new Scanner(System.in);
        while (input.hasNextLine()) {
            String[] command = input.nextLine().trim().split("\\s+");
            switch (command[0].toUpperCase(Locale.ROOT)) {
                case "L" -> tree.print(order, stackRequired);
                case "E" -> { return; }
                case "S" -> {
                    List<String> records = new ArrayList<>();
                    writeRecords(tree.root, records);
                    Files.write(file, records);
                }
                case "A", "D" -> {
                    if (command.length != 2 || !command[1].matches("[1-9][0-9]{0,9}")) {
                        System.out.println("Укажите натуральный ключ.");
                        continue;
                    }
                    long candidate = Long.parseLong(command[1]);
                    if (candidate >= Integer.MAX_VALUE) {
                        System.out.println("Ключ должен быть меньше maxint.");
                        continue;
                    }
                    int key = (int) candidate;
                    if (command[0].equalsIgnoreCase("A")) {
                        if (tree.contains(key)) {
                            System.out.println("Ключ уже существует.");
                        } else {
                            tree.add(new Node(key, promptRecord(input, key)));
                        }
                    } else if (tree.contains(key)) {
                        tree.remove(key);
                    } else {
                        System.out.println("Ключ не найден.");
                    }
                }
                default -> System.out.println("Команды: L, D n, A n, S, E.");
            }
        }
    }
}
