package ru.mirea.task23;

/** Each static operation receives its queue explicitly; contracts follow Queue. */
public final class ArrayQueueADT {
    private final ArrayQueue data = new ArrayQueue();
    public static void enqueue(ArrayQueueADT q, Object item) { q.data.enqueue(item); }
    public static Object element(ArrayQueueADT q) { return q.data.element(); }
    public static Object dequeue(ArrayQueueADT q) { return q.data.dequeue(); }
    public static int size(ArrayQueueADT q) { return q.data.size(); }
    public static boolean isEmpty(ArrayQueueADT q) { return q.data.isEmpty(); }
    public static void clear(ArrayQueueADT q) { q.data.clear(); }
}
