package ru.mirea.task7.core;

import ru.mirea.task6.core.Examples.Book;
import ru.mirea.task6.core.Examples.Magazine;
import ru.mirea.task6.core.Examples.Movable;
import ru.mirea.task6.core.Examples.MovableRectangle;
import ru.mirea.task6.core.Examples.Printable;

public final class Main {
    interface MathCalculable {
        double PI = Math.PI;
        double pow(double base, double exponent);
        double modulus(double real, double imaginary);
    }

    static final class MathFunc implements MathCalculable {
        public double pow(double base, double exponent) { return Math.pow(base, exponent); }
        public double modulus(double real, double imaginary) { return Math.hypot(real, imaginary); }
        double circumference(double radius) { return 2 * PI * radius; }
    }

    public static void main(String[] args) {
        MovableRectangle rectangle = new MovableRectangle(0, 0, 4, 6, 2, 3);
        Movable movable = rectangle;
        movable.moveRight();
        movable.moveUp();
        System.out.println(rectangle.SpeedTest() + " " + rectangle);

        MathFunc calculator = new MathFunc();
        System.out.println(calculator.pow(2, 5) + " " + calculator.modulus(3, 4));
        System.out.println(calculator.circumference(1));
        Printable[] items = {new Book("Книга"), new Magazine("Журнал")};
        Magazine.printMagazines(items);
        Book.printBooks(items);
    }
}
