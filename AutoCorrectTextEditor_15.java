import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.Map;
import java.util.regex.Pattern;

public class AutoCorrectTextEditor_15 extends JFrame {
    private final JTextArea textArea = new JTextArea();
    private final JFileChooser fileChooser = new JFileChooser();

    // Словарь автозамены: "неправильное слово" -> "правильное слово"
    private static final Map<String, String> DICTIONARY = Map.of(
            "превет", "привет",
            "ошыбка", "ошибка",
            "калькулятар", "калькулятор",
            "програма", "программа",
            "правельно", "правильно"
    );

    public AutoCorrectTextEditor_15() {
        setTitle("Редактор с автозаменой в отдельном потоке");
        setSize(620, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        textArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        add(new JScrollPane(textArea), BorderLayout.CENTER);

        JLabel hintLabel = new JLabel(" Введите слово с ошибкой и нажмите Пробел: превет, ошыбка, програма, правельно");
        add(hintLabel, BorderLayout.SOUTH);

        setupMenu();
        setupAutoCorrectListener();
    }

    private void setupMenu() {
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("Файл");

        JMenuItem openItem = new JMenuItem("Открыть");
        JMenuItem saveItem = new JMenuItem("Сохранить");

        openItem.addActionListener(e -> openFile());
        saveItem.addActionListener(e -> saveFile());

        fileMenu.add(openItem);
        fileMenu.add(saveItem);
        menuBar.add(fileMenu);
        setJMenuBar(menuBar);
    }

    private void setupAutoCorrectListener() {
        textArea.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                    String snapshot = textArea.getText();
                    // Запуск проверки и замены в отдельном потоке
                    new Thread(() -> runAutoCorrection(snapshot)).start();
                }
            }
        });
    }

    private void runAutoCorrection(String originalText) {
        String updatedText = originalText;

        for (Map.Entry<String, String> entry : DICTIONARY.entrySet()) {
            // Флаг (?iuU) включает поддержку кириллицы для \b и игнорирование регистра
            String regex = "(?iuU)\\b" + Pattern.quote(entry.getKey()) + "\\b";
            updatedText = updatedText.replaceAll(regex, entry.getValue());
        }

        if (!updatedText.equals(originalText)) {
            final String finalText = updatedText;
            final int lengthDiff = finalText.length() - originalText.length();

            // Обновляем интерфейс строго в потоке диспетчеризации событий Swing (EDT)
            SwingUtilities.invokeLater(() -> {
                if (textArea.getText().equals(originalText)) {
                    int caretPos = textArea.getCaretPosition();
                    textArea.setText(finalText);
                    int newCaretPos = Math.max(0, Math.min(finalText.length(), caretPos + lengthDiff));
                    textArea.setCaretPosition(newCaretPos);
                }
            });
        }
    }

    private void openFile() {
        if (fileChooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            try {
                textArea.setText(Files.readString(file.toPath(), StandardCharsets.UTF_8));
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Ошибка открытия: " + ex.getMessage(),
                        "Ошибка", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void saveFile() {
        if (fileChooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            try {
                Files.writeString(file.toPath(), textArea.getText(), StandardCharsets.UTF_8);
                JOptionPane.showMessageDialog(this, "Файл сохранён.",
                        "Успех", JOptionPane.INFORMATION_MESSAGE);
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Ошибка сохранения: " + ex.getMessage(),
                        "Ошибка", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AutoCorrectTextEditor_15().setVisible(true));
    }
}