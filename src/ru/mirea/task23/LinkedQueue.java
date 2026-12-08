package ru.mirea.task23;

public final class LinkedQueue extends AbstractQueue {
    private static final class Node {
        final Object item; Node next;
        Node(Object item) { this.item = item; }
    }
    // Empty: both ends null. Otherwise last is reachable from first and last.next is null.
    private Node first, last;
    protected void append(Object item) {
        Node node = new Node(item);
        if (last == null) first = node;
        else last.next = node;
        last = node;
    }
    protected Object peek() { return first.item; }
    protected Object remove() {
        Object item = first.item;
        first = first.next;
        if (first == null) last = null;
        return item;
    }
    protected void reset() { first = null; last = null; }
}
