package ru.mirea.task23;

public final class ArrayQueue extends AbstractQueue {
    // Live items occupy (head + i) % array.length, for 0 <= i < size().
    private Object[] array = new Object[4];
    private int head;
    protected void append(Object item) {
        int n = size();
        if (n == array.length) {
            Object[] grown = new Object[Math.multiplyExact(n, 2)];
            int first = n - head;
            System.arraycopy(array, head, grown, 0, first);
            System.arraycopy(array, 0, grown, first, head);
            array = grown;
            head = 0;
        }
        array[(int)((head + (long)n) % array.length)] = item;
    }
    protected Object peek() { return array[head]; }
    protected Object remove() {
        Object item = array[head];
        array[head] = null;
        head = (head + 1) % array.length;
        return item;
    }
    protected void reset() { array = new Object[4]; head = 0; }
}
