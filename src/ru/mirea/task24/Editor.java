package ru.mirea.task24;

import java.awt.*;
import java.awt.event.*;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import javax.swing.*;
interface IDocument {
    JComponent component();
    Path path();
    void save(Path path) throws IOException;
}
interface ICreateDocument {
    IDocument CreateNew();
    IDocument CreateOpen(Path path) throws IOException;
}
final class TextDocument implements IDocument {
    private final JTextArea area = new JTextArea(20, 60);
    private final JScrollPane view = new JScrollPane(area);
    private Path path;
    TextDocument(String text, Path path) { this.path = path; area.setText(text); }
    public JComponent component() { return view; }
    public Path path() { return path; }
    public void save(Path target) throws IOException {
        Files.writeString(target, area.getText(), StandardCharsets.UTF_8);
        path = target;
    }
}
final class CreateTextDocument implements ICreateDocument {
    public IDocument CreateNew() { return new TextDocument("", null); }
    public IDocument CreateOpen(Path path) throws IOException {
        return new TextDocument(Files.readString(path, StandardCharsets.UTF_8), path);
    }
}
public class Editor extends JFrame {
    private final ICreateDocument factory;
    private final JPanel host = new JPanel(new BorderLayout());
    private IDocument document;
    Editor(ICreateDocument factory) {
        super("Редактор документов");
        this.factory = factory;
        var menus = new JMenuBar();
        var file = new JMenu("File");
        menu(file, "New", () -> showDocument(factory.CreateNew()));
        menu(file, "Open", () -> {
            var chooser = new JFileChooser();
            if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION)
                showDocument(factory.CreateOpen(chooser.getSelectedFile().toPath()));
        });
        menu(file, "Save", this::save);
        menu(file, "Exit", this::dispose);
        menus.add(file);
        setJMenuBar(menus); setContentPane(host);
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        showDocument(factory.CreateNew()); pack(); setLocationByPlatform(true);
    }
    private interface IOAction { void run() throws IOException; }
    private void menu(JMenu menu, String label, IOAction action) {
        var item = new JMenuItem(label);
        item.addActionListener(e -> {
            try { action.run(); }
            catch (IOException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Ошибка файла", JOptionPane.ERROR_MESSAGE);
            }
        });
        menu.add(item);
    }
    private void showDocument(IDocument selected) {
        document = selected;
        host.removeAll(); host.add(document.component()); host.revalidate(); host.repaint();
    }
    private void save() throws IOException {
        Path target = document.path();
        if (target == null) {
            var chooser = new JFileChooser();
            if (chooser.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) return;
            target = chooser.getSelectedFile().toPath();
            if (Files.exists(target) && JOptionPane.showConfirmDialog(this, "Перезаписать файл?",
                    "Сохранить", JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) return;
        }
        document.save(target);
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Editor(new CreateTextDocument()).setVisible(true));
    }
}
