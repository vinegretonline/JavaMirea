package ru.mirea.task23;

import java.util.NoSuchElementException;
public class QueueTest {
    static void check(boolean ok) { if (!ok) throw new AssertionError(); }
    static void test(Queue q) {
        check(q.isEmpty());
        try { q.dequeue(); throw new AssertionError(); } catch (NoSuchElementException expected) {}
        try { q.element(); throw new AssertionError(); } catch (NoSuchElementException expected) {}
        try { q.enqueue(null); throw new AssertionError(); } catch (NullPointerException expected) {}
        for (int i = 0; i < 4; i++) q.enqueue(i);
        check(q.dequeue().equals(0) && q.dequeue().equals(1));
        for (int i = 4; i < 100; i++) q.enqueue(i);
        check(q.size() == 98);
        for (int i = 2; i < 100; i++) {
            check(q.element().equals(i));
            check(q.dequeue().equals(i));
        }
        q.enqueue("x"); q.clear(); check(q.isEmpty() && q.size() == 0);
        q.enqueue("y"); check(q.dequeue().equals("y"));
    }
    public static void main(String[] args) {
        test(new ArrayQueue()); test(new LinkedQueue());
        test(new Queue() {
            public void enqueue(Object item) { ArrayQueueModule.enqueue(item); }
            public Object element() { return ArrayQueueModule.element(); }
            public Object dequeue() { return ArrayQueueModule.dequeue(); }
            public int size() { return ArrayQueueModule.size(); }
            public boolean isEmpty() { return ArrayQueueModule.isEmpty(); }
            public void clear() { ArrayQueueModule.clear(); }
        });
        ArrayQueueADT a = new ArrayQueueADT(), b = new ArrayQueueADT();
        test(new Queue() {
            public void enqueue(Object item) { ArrayQueueADT.enqueue(a, item); }
            public Object element() { return ArrayQueueADT.element(a); }
            public Object dequeue() { return ArrayQueueADT.dequeue(a); }
            public int size() { return ArrayQueueADT.size(a); }
            public boolean isEmpty() { return ArrayQueueADT.isEmpty(a); }
            public void clear() { ArrayQueueADT.clear(a); }
        });
        ArrayQueueADT.enqueue(b, "other"); check(ArrayQueueADT.isEmpty(a));
        check(ArrayQueueADT.dequeue(b).equals("other"));
        System.out.println("QueueTest: OK");
    }
}
