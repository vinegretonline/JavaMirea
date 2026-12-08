package ru.mirea.task22;

import java.util.ArrayDeque;
import java.util.Deque;
public final class RpnModel {
    public double evaluate(String expression) {
        if (expression == null || expression.isBlank())
            throw new IllegalArgumentException("Введите выражение");
        Deque<Double> stack = new ArrayDeque<>();
        for (String token : expression.strip().split("\\s+")) {
            switch (token) {
                case "+", "-", "*", "/" -> {
                    if (stack.size() < 2)
                        throw new IllegalArgumentException("Недостаточно операндов для «" + token + "»");
                    double right = stack.pop(), left = stack.pop();
                    if (token.equals("/") && right == 0)
                        throw new IllegalArgumentException("Деление на ноль");
                    double result = switch (token) {
                        case "+" -> left + right;
                        case "-" -> left - right;
                        case "*" -> left * right;
                        default -> left / right;
                    };
                    if (!Double.isFinite(result)) throw new IllegalArgumentException("Переполнение");
                    stack.push(result);
                }
                default -> {
                    double number;
                    try { number = Double.parseDouble(token); }
                    catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Неизвестный элемент: " + token);
                    }
                    if (!Double.isFinite(number)) throw new IllegalArgumentException("Неконечное число");
                    stack.push(number);
                }
            }
        }
        if (stack.size() != 1) throw new IllegalArgumentException("Остались лишние операнды");
        return stack.pop();
    }
}
