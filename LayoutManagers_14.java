import javax.swing.*;
import java.awt.*;

public class LayoutManagers_14 extends JFrame {
    public LayoutManagers_14() {
        setTitle("BorderLayout (JFrame) + FlowLayout (JPanel)");
        setSize(500, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // 1. Менеджер компоновки главного окна JFrame — BorderLayout
        setLayout(new BorderLayout(10, 10));

        // 2. Вложенная панель JPanel с менеджером компоновки FlowLayout
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        topPanel.setBackground(new Color(230, 240, 250));

        JLabel statusLabel = new JLabel("Нажмите любую кнопку на верхней панели", SwingConstants.CENTER);
        statusLabel.setFont(new Font("SansSerif", Font.PLAIN, 16));

        JButton btn1 = new JButton("Кнопка 1");
        JButton btn2 = new JButton("Кнопка 2");
        JButton btn3 = new JButton("Кнопка 3");

        btn1.addActionListener(e -> statusLabel.setText("Выбрана Кнопка 1 (FlowLayout внутри BorderLayout.NORTH)"));
        btn2.addActionListener(e -> statusLabel.setText("Выбрана Кнопка 2 (FlowLayout внутри BorderLayout.NORTH)"));
        btn3.addActionListener(e -> statusLabel.setText("Выбрана Кнопка 3 (FlowLayout внутри BorderLayout.NORTH)"));

        topPanel.add(btn1);
        topPanel.add(btn2);
        topPanel.add(btn3);

        add(topPanel, BorderLayout.NORTH);
        add(statusLabel, BorderLayout.CENTER);
        add(new JLabel("Нижняя область (BorderLayout.SOUTH)", SwingConstants.CENTER), BorderLayout.SOUTH);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LayoutManagers_14().setVisible(true));
    }
}