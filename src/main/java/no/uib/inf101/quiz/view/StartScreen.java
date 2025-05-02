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

/**
 * A full-screen start window where the user selects quiz category
 * and difficulty before starting the quiz
 */
public class StartScreen extends JFrame {
    private final JPanel panel = new JPanel(new GridLayout(0, 1, 10, 10));
    private final JLabel titleLabel = new JLabel("Velg kategori", SwingConstants.CENTER);

    /**
     * Constructs and displays the start screen
     *
     * Sets up full-screen mode, basic layout, and initial title
     */
    public StartScreen() {
        super("Quiz");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout());
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setUndecorated(true);
        setLocationRelativeTo(null);

        panel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));
        panel.setBackground(new Color(240, 240, 255));

        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 50));
        titleLabel.setForeground(new Color(50, 50, 120));

        panel.add(titleLabel);
        add(panel);
        setVisible(true);
    }

    /**
     * Shows the buttons for selecting quiz category:
     * Sport, Nyheter, and Historie
     *
     * @param sportsListener  listener for the Sport button
     * @param newsListener    listener for the Nyheter button
     * @param historyListener listener for the Historie button
     */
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

    /**
     * Shows the buttons for selecting difficulty level,
     * along with information about scoring and penalties
     *
     * @param difficultyListener listener for all difficulty buttons
     */
    public void showDifficultyOptions(ActionListener difficultyListener) {
        panel.removeAll();
        titleLabel.setText("VELG VANSKELIGHETSGRAD");
        panel.add(titleLabel);

        JLabel info = new JLabel(
                "POENG PER SPØRSMÅL: Vanskelig: 30 poeng / Medium: 20 poeng / Lett: 10 poeng",
                SwingConstants.CENTER);
        info.setFont(new Font("SansSerif", Font.PLAIN, 22));
        info.setForeground(new Color(40, 40, 80));
        panel.add(info);

        JLabel penalty = new JLabel(
                "POENGSTRAFF PER SPØRSMÅL: Lett: -10 poeng / Medium: -5 poeng / Vanskelig: -1 poeng",
                SwingConstants.CENTER);
        penalty.setFont(new Font("SansSerif", Font.PLAIN, 18));
        penalty.setForeground(new Color(100, 0, 0));
        panel.add(penalty);

        panel.add(styledButton("Lett", difficultyListener, new Color(144, 238, 144)));
        panel.add(styledButton("Medium", difficultyListener, new Color(255, 223, 0)));
        panel.add(styledButton("Vanskelig", difficultyListener, new Color(255, 99, 71)));

        revalidate();
        repaint();
    }

    // Private helper to create a uniformly styled button
    private JButton styledButton(String text, ActionListener listener) {
        return styledButton(text, listener, new Color(220, 230, 250));
    }

    private JButton styledButton (String text, ActionListener listener,
            Color bgColor) {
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
