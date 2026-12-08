package ru.mirea.task5;

import java.awt.Color;
import java.awt.Graphics2D;
import java.util.Objects;

public abstract class Shape {
    public static class Position {
        private int x;
        private int y;

        public Position(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public final int x() { return x; }
        public final int y() { return y; }

        protected final void translate(int dx, int dy) {
            x += dx;
            y += dy;
        }

        @Override public String toString() { return "(" + x + ", " + y + ")"; }
    }

    private final Color color;
    private final Position position;

    protected Shape(Color color, Position position) {
        this.color = Objects.requireNonNull(color);
        this.position = Objects.requireNonNull(position);
    }

    public final void draw(Graphics2D graphics) {
        graphics.setColor(color);
        paint(graphics, position.x(), position.y());
    }

    protected abstract void paint(Graphics2D graphics, int x, int y);
}
