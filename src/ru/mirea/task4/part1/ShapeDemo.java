package ru.mirea.task4.part1;

public final class ShapeDemo {
    static abstract class Shape {
        protected String color;
        protected boolean filled;

        Shape(String color, boolean filled) {
            this.color = color;
            this.filled = filled;
        }

        public String getColor() { return color; }
        public void setColor(String color) { this.color = color; }
        public boolean isFilled() { return filled; }
        public void setFilled(boolean filled) { this.filled = filled; }

        public abstract String getType();
        public abstract double getArea();
        public abstract double getPerimeter();

        @Override
        public String toString() {
            return getType() + "[color=" + color + ", filled=" + filled + "]";
        }
    }

    static final class Circle extends Shape {
        private final double radius;

        Circle(double radius, String color, boolean filled) {
            super(color, filled);
            this.radius = radius;
        }

        public double getRadius() { return radius; }
        public String getType() { return "Circle"; }
        public double getArea() { return Math.PI * radius * radius; }
        public double getPerimeter() { return 2 * Math.PI * radius; }

        @Override
        public String toString() {
            return super.toString() + " radius=" + radius;
        }
    }

    static class Rectangle extends Shape {
        private final double width;
        private final double length;

        Rectangle(double width, double length, String color, boolean filled) {
            super(color, filled);
            this.width = width;
            this.length = length;
        }

        public double getLength() { return length; }
        public double getWidth() { return width; }
        public String getType() { return "Rectangle"; }
        public double getArea() { return width * length; }
        public double getPerimeter() { return 2 * (width + length); }

        @Override
        public String toString() {
            return super.toString() + " width=" + width + ", length=" + length;
        }
    }

    static final class Square extends Rectangle {
        Square(double side) {
            super(side, side, "black", false);
        }

        public double getSide() { return getWidth(); }
        public String getType() { return "Square"; }

        @Override
        public String toString() {
            return super.toString() + " side=" + getSide();
        }
    }

    public static void main(String[] args) {
        Shape[] shapes = {new Circle(5.5, "red", false),
                new Rectangle(1, 2, "red", false), new Square(6.6)};
        for (Shape shape : shapes) {
            System.out.printf(java.util.Locale.ROOT, "%s: %.2f %.2f%n",
                    shape.getType(), shape.getArea(), shape.getPerimeter());
            System.out.println(shape);
        }
        System.out.println(((Circle) shapes[0]).getRadius());
        System.out.println(((Rectangle) shapes[2]).getLength());
        System.out.println(((Square) shapes[2]).getSide());
    }
}
