package ru.mirea.task5;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.util.Random;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public final class RandomShapes {
    private static final int WIDTH = 600;
    private static final int HEIGHT = 420;

    public static class Circle extends Shape {
        private final int radius;

        public Circle(Color color, Position center, int radius) {
            super(color, center);
            this.radius = radius;
        }

        public final int radius() { return radius; }

        @Override protected void paint(Graphics2D graphics, int x, int y) {
            graphics.fillOval(x - radius, y - radius, radius * 2, radius * 2);
        }
    }

    private static final class Rectangle extends Shape {
        private final int width;
        private final int height;

        Rectangle(Color color, Position position, int width, int height) {
            super(color, position);
            this.width = width;
            this.height = height;
        }

        @Override protected void paint(Graphics2D graphics, int x, int y) {
            graphics.fillRect(x, y, width, height);
        }
    }

    public static Shape[] createShapes(Random random) {
        Shape[] shapes = new Shape[20];
        for (int i = 0; i < shapes.length; i++) {
            Color color = new Color(random.nextInt(0x1000000));
            Shape.Position point = new Shape.Position(45 + random.nextInt(WIDTH - 100),
                    45 + random.nextInt(HEIGHT - 100));
            if (random.nextBoolean()) {
                shapes[i] = new Circle(color, point, 5 + random.nextInt(30));
            } else {
                shapes[i] = new Rectangle(color, point, 10 + random.nextInt(40), 10 + random.nextInt(40));
            }
        }
        return shapes;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Shape[] shapes = createShapes(new Random());
            JPanel panel = new JPanel() {
                @Override protected void paintComponent(Graphics graphics) {
                    super.paintComponent(graphics);
                    Graphics2D canvas = (Graphics2D) graphics.create();
                    try {
                        for (Shape shape : shapes) shape.draw(canvas);
                    } finally {
                        canvas.dispose();
                    }
                }
            };
            panel.setPreferredSize(new Dimension(WIDTH, HEIGHT));
            JFrame window = new JFrame("20 случайных фигур");
            window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            window.setContentPane(panel);
            window.pack();
            window.setLocationByPlatform(true);
            window.setVisible(true);
        });
    }
}
