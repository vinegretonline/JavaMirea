package ru.mirea.task24;

final class Complex {
    private final int real, imaginary;
    Complex(int real, int imaginary) { this.real = real; this.imaginary = imaginary; }
    public int getReal() { return real; }
    public int getImaginary() { return imaginary; }
    public Complex add(Complex other) {
        return new Complex(Math.addExact(real, other.real),
                           Math.addExact(imaginary, other.imaginary));
    }
    public String toString() { return real + (imaginary < 0 ? "" : "+") + imaginary + "i"; }
}
interface CompexAbstractFactory {
    Complex createComplex();
    Complex CreateComplex(int real, int image);
}
final class ConcreteFactory implements CompexAbstractFactory {
    public Complex createComplex() { return CreateComplex(0, 0); }
    public Complex CreateComplex(int real, int image) { return new Complex(real, image); }
}
public class ComplexNumber {
    public static void main(String[] args) {
        try {
            if (args.length != 0 && args.length != 2)
                throw new IllegalArgumentException("Использование: ComplexNumber [real imaginary]");
            CompexAbstractFactory factory = new ConcreteFactory();
            Complex number = args.length == 0 ? factory.createComplex()
                : factory.CreateComplex(Integer.parseInt(args[0]), Integer.parseInt(args[1]));
            System.out.println(number);
        } catch (IllegalArgumentException e) {
            System.err.println("Некорректный ввод: " + e.getMessage());
        }
    }
}
