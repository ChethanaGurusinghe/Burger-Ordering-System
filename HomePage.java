import javax.swing.*;
import java.awt.*;

class HomePage extends JFrame {
    public HomePage(Controller controller) {
        setTitle("Burger Shop Management");
        setSize(900, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel leftPanel = new JPanel();
        leftPanel.setBackground(Color.YELLOW);
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));

        JLabel titleLabel = new JLabel("Welcome to Burgers");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        leftPanel.add(Box.createVerticalStrut(20));
        leftPanel.add(titleLabel);
        leftPanel.add(Box.createVerticalStrut(20));

        try {
            ImageIcon icon = new ImageIcon("F:/chethana/OOP/course work/burger.jpg");
            Image scaled = icon.getImage().getScaledInstance(300, 300, Image.SCALE_SMOOTH);
            JLabel imgLabel = new JLabel(new ImageIcon(scaled));
            imgLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            leftPanel.add(imgLabel);
        } catch (Exception e) {
            JLabel placeholder = new JLabel("[Burger Image]");
            placeholder.setAlignmentX(Component.CENTER_ALIGNMENT);
            leftPanel.add(placeholder);
        }

        add(leftPanel, BorderLayout.CENTER);
        setVisible(true);
    }
}