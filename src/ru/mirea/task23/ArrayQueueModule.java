package ru.mirea.task23;

/** One global queue; all pre/postconditions are those of Queue. */
public final class ArrayQueueModule {
    private static final ArrayQueue QUEUE = new ArrayQueue();
    private ArrayQueueModule() {}
    public static void enqueue(Object item) { QUEUE.enqueue(item); }
    public static Object element() { return QUEUE.element(); }
    public static Object dequeue() { return QUEUE.dequeue(); }
    public static int size() { return QUEUE.size(); }
    public static boolean isEmpty() { return QUEUE.isEmpty(); }
    public static void clear() { QUEUE.clear(); }
}
