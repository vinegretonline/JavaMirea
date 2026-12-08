package ru.mirea.task6.core;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.stream.IntStream;

/** StringBuilder delegation with undo and change observers. */
public final class UndoBuilder implements Appendable, CharSequence {
    private record Snapshot(String value, int capacity) {}

    private StringBuilder text;
    private final Deque<Snapshot> history = new ArrayDeque<>();
    private final List<Consumer<String>> listeners = new ArrayList<>();

    public UndoBuilder() { text = new StringBuilder(); }
    public UndoBuilder(int capacity) { text = new StringBuilder(capacity); }
    public UndoBuilder(String value) { text = new StringBuilder(value); }
    public UndoBuilder(CharSequence value) { text = new StringBuilder(value); }

    public void onChange(Consumer<String> listener) { listeners.add(Objects.requireNonNull(listener)); }
    public boolean removeListener(Consumer<String> listener) { return listeners.remove(listener); }

    private UndoBuilder change(Consumer<StringBuilder> operation) {
        Snapshot before = new Snapshot(text.toString(), text.capacity());
        operation.accept(text);
        if (!before.value().contentEquals(text) || before.capacity() != text.capacity()) {
            history.push(before);
            notifyListeners();
        }
        return this;
    }

    public boolean undo() {
        if (history.isEmpty()) return false;
        Snapshot previous = history.pop();
        text = new StringBuilder(previous.capacity()).append(previous.value());
        notifyListeners();
        return true;
    }

    private void notifyListeners() {
        String current = text.toString();
        for (Consumer<String> listener : List.copyOf(listeners)) listener.accept(current);
    }

    public int compareTo(StringBuilder value) { return text.compareTo(value); }
    public UndoBuilder append(Object value) { return change(builder -> builder.append(value)); }
    public UndoBuilder append(String value) { return change(builder -> builder.append(value)); }
    public UndoBuilder append(StringBuffer value) { return change(builder -> builder.append(value)); }
    @Override public UndoBuilder append(CharSequence value) { return change(builder -> builder.append(value)); }
    @Override public UndoBuilder append(CharSequence value, int start, int end) { return change(builder -> builder.append(value, start, end)); }
    public UndoBuilder append(char[] value) { return change(builder -> builder.append(value)); }
    public UndoBuilder append(char[] value, int offset, int length) { return change(builder -> builder.append(value, offset, length)); }
    public UndoBuilder append(boolean value) { return change(builder -> builder.append(value)); }
    @Override public UndoBuilder append(char value) { return change(builder -> builder.append(value)); }
    public UndoBuilder append(int value) { return change(builder -> builder.append(value)); }
    public UndoBuilder append(long value) { return change(builder -> builder.append(value)); }
    public UndoBuilder append(float value) { return change(builder -> builder.append(value)); }
    public UndoBuilder append(double value) { return change(builder -> builder.append(value)); }
    public UndoBuilder appendCodePoint(int value) { return change(builder -> builder.appendCodePoint(value)); }
    public UndoBuilder delete(int start, int end) { return change(builder -> builder.delete(start, end)); }
    public UndoBuilder deleteCharAt(int index) { return change(builder -> builder.deleteCharAt(index)); }
    public UndoBuilder replace(int start, int end, String value) { return change(builder -> builder.replace(start, end, value)); }
    public UndoBuilder insert(int index, char[] value, int offset, int length) { return change(builder -> builder.insert(index, value, offset, length)); }
    public UndoBuilder insert(int index, Object value) { return change(builder -> builder.insert(index, value)); }
    public UndoBuilder insert(int index, String value) { return change(builder -> builder.insert(index, value)); }
    public UndoBuilder insert(int index, char[] value) { return change(builder -> builder.insert(index, value)); }
    public UndoBuilder insert(int index, CharSequence value) { return change(builder -> builder.insert(index, value)); }
    public UndoBuilder insert(int index, CharSequence value, int start, int end) { return change(builder -> builder.insert(index, value, start, end)); }
    public UndoBuilder insert(int index, boolean value) { return change(builder -> builder.insert(index, value)); }
    public UndoBuilder insert(int index, char value) { return change(builder -> builder.insert(index, value)); }
    public UndoBuilder insert(int index, int value) { return change(builder -> builder.insert(index, value)); }
    public UndoBuilder insert(int index, long value) { return change(builder -> builder.insert(index, value)); }
    public UndoBuilder insert(int index, float value) { return change(builder -> builder.insert(index, value)); }
    public UndoBuilder insert(int index, double value) { return change(builder -> builder.insert(index, value)); }
    public int indexOf(String value) { return text.indexOf(value); }
    public int indexOf(String value, int fromIndex) { return text.indexOf(value, fromIndex); }
    public int lastIndexOf(String value) { return text.lastIndexOf(value); }
    public int lastIndexOf(String value, int fromIndex) { return text.lastIndexOf(value, fromIndex); }
    public UndoBuilder reverse() { return change(builder -> builder.reverse()); }
    @Override public String toString() { return text.toString(); }
    @Override public IntStream codePoints() { return text.codePoints(); }
    @Override public IntStream chars() { return text.chars(); }
    public String substring(int start, int end) { return text.substring(start, end); }
    @Override public CharSequence subSequence(int start, int end) { return text.subSequence(start, end); }
    public String substring(int start) { return text.substring(start); }
    public void setCharAt(int index, char value) { change(builder -> builder.setCharAt(index, value)); }
    public void getChars(int start, int end, char[] destination, int destinationStart) { text.getChars(start, end, destination, destinationStart); }
    public int offsetByCodePoints(int index, int codePointOffset) { return text.offsetByCodePoints(index, codePointOffset); }
    public int codePointCount(int begin, int end) { return text.codePointCount(begin, end); }
    public int codePointBefore(int index) { return text.codePointBefore(index); }
    public int codePointAt(int index) { return text.codePointAt(index); }
    @Override public char charAt(int index) { return text.charAt(index); }
    public void setLength(int length) { change(builder -> builder.setLength(length)); }
    public void trimToSize() { change(builder -> builder.trimToSize()); }
    public void ensureCapacity(int minimumCapacity) { change(builder -> builder.ensureCapacity(minimumCapacity)); }
    public int capacity() { return text.capacity(); }
    @Override public int length() { return text.length(); }
}
