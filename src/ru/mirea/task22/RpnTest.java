package ru.mirea.task22;

public class RpnTest {
    private static final RpnModel MODEL = new RpnModel();
    static void expect(String expr, double expected) {
        if (Math.abs(MODEL.evaluate(expr) - expected) > 1e-9) throw new AssertionError(expr);
    }
    static void rejects(String expr, String fragment) {
        try { MODEL.evaluate(expr); throw new AssertionError("Принято: " + expr); }
        catch (IllegalArgumentException e) {
            if (!e.getMessage().contains(fragment)) throw new AssertionError(e);
        }
    }
    public static void main(String[] args) {
        expect("2 3 + 4 *", 20); expect("8 2 -", 6); expect("6 4 /", 1.5);
        expect(" -2\t2.5 + ", .5); expect("4", 4);
        rejects("+", "Недостаточно"); rejects("2 +", "Недостаточно");
        rejects("2 0 /", "Деление на ноль"); rejects("2 3", "лишние");
        rejects("", "Введите"); rejects("1 x +", "Неизвестный");
        System.out.println("RpnTest: OK");
    }
}
