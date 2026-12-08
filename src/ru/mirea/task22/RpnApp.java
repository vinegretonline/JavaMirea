package ru.mirea.task22;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionListener;
import javax.swing.*;
final class RpnView extends JFrame {
    private final JTextField expression = new JTextField(28);
    private final JLabel output = new JLabel("Пример: 2 3 + 4 *");
    private final JButton calculate = new JButton("Вычислить");
    RpnView() {
        super("Калькулятор ОПЗ");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        var input = new JPanel(new FlowLayout());
        input.add(new JLabel("Выражение:")); input.add(expression); input.add(calculate);
        var content = new JPanel(new BorderLayout(8, 8));
        content.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        content.add(input, BorderLayout.NORTH);
        content.add(output, BorderLayout.CENTER);
        setContentPane(content); getRootPane().setDefaultButton(calculate);
        pack(); setLocationByPlatform(true);
    }
    String expression() { return expression.getText(); }
    void onCalculate(ActionListener action) { calculate.addActionListener(action); }
    void result(String text) { output.setText(text); }
}
final class RpnController {
    RpnController(RpnModel model, RpnView view) {
        view.onCalculate(e -> {
            try { view.result("Результат: " + model.evaluate(view.expression())); }
            catch (IllegalArgumentException ex) { view.result("Ошибка: " + ex.getMessage()); }
        });
    }
}
public class RpnApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            RpnView view = new RpnView();
            new RpnController(new RpnModel(), view);
            view.setVisible(true);
        });
    }
}
