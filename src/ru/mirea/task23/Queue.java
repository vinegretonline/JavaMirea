package ru.mirea.task23;

/** FIFO of non-null objects. Invariant: size >= 0; indices 0..size-1 represent insertion order. */
public interface Queue {
    /** Pre: item != null. Post: old sequence followed by item. */
    void enqueue(Object item);
    /** Pre: not empty. Post: returns head; sequence unchanged. */
    Object element();
    /** Pre: not empty. Post: returns old head; sequence becomes old tail. */
    Object dequeue();
    /** Post: returns number of items; sequence unchanged. */
    int size();
    /** Post: returns size == 0; sequence unchanged. */
    boolean isEmpty();
    /** Post: sequence is empty. */
    void clear();
}
