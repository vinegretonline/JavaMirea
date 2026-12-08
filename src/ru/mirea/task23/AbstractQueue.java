package ru.mirea.task23;

import java.util.NoSuchElementException;
import java.util.Objects;
public abstract class AbstractQueue implements Queue {
    private int size;
    public final int size() { return size; }
    public final boolean isEmpty() { return size == 0; }
    public final void enqueue(Object item) { append(Objects.requireNonNull(item)); size++; }
    public final Object element() { check(); return peek(); }
    public final Object dequeue() { check(); Object item = remove(); size--; return item; }
    public final void clear() { reset(); size = 0; }
    private void check() { if (isEmpty()) throw new NoSuchElementException("empty queue"); }
    protected abstract void append(Object item);
    protected abstract Object peek();
    protected abstract Object remove();
    protected abstract void reset();
}
