package ru.mirea.task30;

import java.util.ArrayList;
import java.util.List;

public final class Main {
    private static final class Node {
        int value;
        Node left;
        Node right;

        Node(int value) {
            this.value = value;
        }
    }

    private Node root;

    private static Node insert(Node node, int value) {
        if (node == null) {
            return new Node(value);
        }
        if (value < node.value) {
            node.left = insert(node.left, value);
        } else if (value > node.value) {
            node.right = insert(node.right, value);
        }
        return node;
    }

    private static Node delete(Node node, int value) {
        if (node == null) {
            return null;
        }
        if (value < node.value) {
            node.left = delete(node.left, value);
        } else if (value > node.value) {
            node.right = delete(node.right, value);
        } else {
            if (node.left == null) {
                return node.right;
            }
            if (node.right == null) {
                return node.left;
            }
            Node successor = node.right;
            while (successor.left != null) {
                successor = successor.left;
            }
            node.value = successor.value;
            node.right = delete(node.right, successor.value);
        }
        return node;
    }

    private static void inOrder(Node node, List<Integer> values) {
        if (node != null) {
            inOrder(node.left, values);
            values.add(node.value);
            inOrder(node.right, values);
        }
    }

    private List<Integer> values() {
        List<Integer> values = new ArrayList<>();
        inOrder(root, values);
        return values;
    }

    private static int height(Node node) {
        return node == null ? 0 : 1 + Math.max(height(node.left), height(node.right));
    }

    private static int exerciseHeight(int... firstKeys) {
        Node tree = null;
        for (int key : firstKeys) {
            tree = insert(tree, key);
        }
        for (int first : new int[]{1, 2}) {
            for (int key = first; key <= 64; key += 2) {
                tree = insert(tree, key);
            }
        }
        return height(tree);
    }

    public static void main(String[] args) {
        Main tree = new Main();
        for (int key : new int[]{50, 30, 70, 20, 40, 60, 80, 35, 45, 65}) {
            tree.root = insert(tree.root, key);
        }
        System.out.println(tree.values());
        tree.root = delete(tree.root, 50);
        System.out.println(tree.values());
        tree.root = null;
        System.out.println(tree.values());
        System.out.println(exerciseHeight());
        System.out.println(exerciseHeight(32, 16, 48));
    }
}
