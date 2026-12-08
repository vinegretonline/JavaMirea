package ru.mirea.task6.core;

import java.awt.Color;
import ru.mirea.task5.Shape;
import ru.mirea.task5.RandomShapes.Circle;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public final class Examples {
    public interface Movable {
        void moveUp();
        void moveDown();
        void moveLeft();
        void moveRight();
    }

    public static final class MovablePoint extends Shape.Position implements Movable {
        private final int xSpeed;
        private final int ySpeed;

        public MovablePoint(int x, int y, int xSpeed, int ySpeed) {
            super(x, y);
            this.xSpeed = xSpeed;
            this.ySpeed = ySpeed;
        }

        public boolean sameSpeed(MovablePoint other) {
            return xSpeed == other.xSpeed && ySpeed == other.ySpeed;
        }

        public void moveUp() { translate(0, -ySpeed); }
        public void moveDown() { translate(0, ySpeed); }
        public void moveLeft() { translate(-xSpeed, 0); }
        public void moveRight() { translate(xSpeed, 0); }

    }

    public static final class MovableCircle extends Circle implements Movable {
        private final MovablePoint center;

        public MovableCircle(MovablePoint center, int radius) {
            super(Color.BLUE, center, radius);
            this.center = center;
        }

        public MovablePoint center() { return center; }
        public void moveUp() { center.moveUp(); }
        public void moveDown() { center.moveDown(); }
        public void moveLeft() { center.moveLeft(); }
        public void moveRight() { center.moveRight(); }
    }

    public static final class MovableRectangle implements Movable {
        private final MovablePoint topLeft;
        private final MovablePoint bottomRight;

        public MovableRectangle(int x1, int y1, int x2, int y2, int xSpeed, int ySpeed) {
            this(new MovablePoint(x1, y1, xSpeed, ySpeed), new MovablePoint(x2, y2, xSpeed, ySpeed));
        }

        public MovableRectangle(MovablePoint topLeft, MovablePoint bottomRight) {
            this.topLeft = topLeft;
            this.bottomRight = bottomRight;
            if (topLeft == bottomRight || !SpeedTest()) throw new IllegalArgumentException("Нужны две точки с одной скоростью");
        }

        public boolean SpeedTest() { return topLeft.sameSpeed(bottomRight); }
        public void moveUp() { topLeft.moveUp(); bottomRight.moveUp(); }
        public void moveDown() { topLeft.moveDown(); bottomRight.moveDown(); }
        public void moveLeft() { topLeft.moveLeft(); bottomRight.moveLeft(); }
        public void moveRight() { topLeft.moveRight(); bottomRight.moveRight(); }
        @Override public String toString() { return topLeft + " — " + bottomRight; }
    }

    interface Nameable { String getName(); }
    interface Priceable { int getPrice(); }

    record Planet(String name) implements Nameable {
        public String getName() { return name; }
    }
    record Monitor(int diagonal, int price) implements Priceable {
        public int getPrice() { return price; }
    }
    record Processor(String model, int price) implements Priceable {
        public int getPrice() { return price; }
    }
    record Memory(int gigabytes) {}
    enum Brand { ALPHA, BETA }

    record Computer(Brand brand, Processor processor, Memory memory, Monitor monitor)
            implements Nameable, Priceable {
        public String getName() { return brand.name(); }
        public int getPrice() { return processor.getPrice() + monitor.getPrice(); }
    }

    public interface Printable { void print(); }

    public record Book(String title) implements Printable {
        public void print() { System.out.println(title); }

        public static void printBooks(Printable[] items) {
            for (Printable item : items) if (item instanceof Book book) book.print();
        }
    }

    public record Magazine(String title) implements Printable {
        public void print() { System.out.println(title); }

        public static void printMagazines(Printable[] items) {
            for (Printable item : items) if (item instanceof Magazine magazine) magazine.print();
        }
    }

    interface Inputable { void read(Scanner input); }

    static final class Shop implements Printable, Inputable {
        private final List<Computer> stock = new ArrayList<>();

        void add(Computer computer) { stock.add(computer); }
        boolean remove(Computer computer) { return stock.remove(computer); }
        List<Computer> find(Brand brand) {
            return stock.stream().filter(computer -> computer.brand() == brand).toList();
        }

        public void read(Scanner input) {
            Brand brand = Brand.valueOf(input.next());
            Processor processor = new Processor(input.next(), input.nextInt());
            Memory memory = new Memory(input.nextInt());
            Monitor monitor = new Monitor(input.nextInt(), input.nextInt());
            add(new Computer(brand, processor, memory, monitor));
        }

        public void print() { stock.forEach(System.out::println); }
    }

    public static void main(String[] args) {
        MovableCircle circle = new MovableCircle(new MovablePoint(0, 0, 1, 2), 5);
        circle.moveDown();
        System.out.println(circle.center());
        Printable[] items = {new Book("Книга"), new Magazine("Журнал")};
        for (Printable item : items) item.print();

        Shop shop = new Shop();
        if (args.length > 0 && args[0].equals("shop")) {
            Scanner input = new Scanner(System.in);
            while (input.hasNext()) shop.read(input);
        } else {
            shop.read(new Scanner("ALPHA DEMO 200 16 24 150"));
        }
        List<Computer> found = shop.find(Brand.ALPHA);
        if (!found.isEmpty()) {
            Nameable named = found.get(0);
            Priceable priced = found.get(0);
            System.out.println(named.getName() + " " + priced.getPrice());
            System.out.println("Удалено: " + shop.remove(found.get(0)));
        }
        Nameable planet = new Planet("Демо");
        System.out.println(planet.getName());
        shop.print();

        UndoBuilder text = new UndoBuilder();
        text.onChange(value -> System.out.println("Текст: " + value));
        text.append("abc");
        text.insert(1, "X");
        text.undo();
    }
}
