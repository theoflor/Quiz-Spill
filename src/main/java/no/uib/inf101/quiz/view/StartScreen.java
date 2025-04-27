package no.uib.inf101.quiz.view;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class StartScreen extends JFrame {
    private final JPanel panel = new JPanel(new GridLayout(0, 1, 10, 10));
    private final JLabel titleLabel = new JLabel("Velg kategori", SwingConstants.CENTER);

    public StartScreen() {
        super("Quiz");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(500, 400);
        setLocationRelativeTo(null);

        panel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));
        panel.setBackground(new Color(240, 240, 255)); 

        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 26));
        titleLabel.setForeground(new Color(50, 50, 120));

        panel.add(titleLabel);
        add(panel);

        setVisible(true);
    }

    public void showCategoryOptions(ActionListener sportsListener,
            ActionListener newsListener,
            ActionListener historyListener) {
        panel.removeAll();
        titleLabel.setText("VELG KATEGORI");
        panel.add(titleLabel);

        panel.add(styledButton("Sport", sportsListener));
        panel.add(styledButton("Nyheter", newsListener));
        panel.add(styledButton("Historie", historyListener));

        revalidate();
        repaint();
    }

    public void showDifficultyOptions(ActionListener difficultyListener) {
        panel.removeAll();
        titleLabel.setText("VELG VANSKELIGHETSGRAD");
        panel.add(titleLabel);

        // Her setter vi inn spesialfarger for hver knapp
        panel.add(styledButton("Lett", difficultyListener, new Color(144, 238, 144))); // Lys grønn
        panel.add(styledButton("Medium", difficultyListener, new Color(255, 223, 0))); // Gul
        panel.add(styledButton("Vanskelig", difficultyListener, new Color(255, 99, 71))); // Rød

        revalidate();
        repaint();
    }

    private JButton styledButton(String text, ActionListener listener) {
        // Standard knappfarge
        return styledButton(text, listener, new Color(220, 230, 250));
    }

    private JButton styledButton(String text, ActionListener listener, Color bgColor) {
        JButton button = new JButton(text);
        button.setActionCommand(text);
        button.setFont(new Font("SansSerif", Font.BOLD, 18));
        button.setBackground(bgColor);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setOpaque(true);
        button.setContentAreaFilled(true);
        button.addActionListener(listener);
        return button;
    }
}
