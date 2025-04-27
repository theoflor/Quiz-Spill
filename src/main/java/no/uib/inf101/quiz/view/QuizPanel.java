package no.uib.inf101.quiz.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

import no.uib.inf101.quiz.controller.QuizController;
import no.uib.inf101.quiz.model.Quiz;

/**
 * View-komponent for quiz, tar seg av layout for alle GameState-tilstander
 */
public class QuizPanel extends JPanel {
    private QuizController controller;
    private JButton[] answerButtons = new JButton[4];
    private final JLabel questionLabel = new JLabel("", SwingConstants.CENTER);
    private final JLabel livesLabel = new JLabel();
    private final JLabel scoreLabel = new JLabel();

    public QuizPanel() {
        // Sett konstant layout i konstruktøren
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setBackground(new Color(240, 240, 255));
        setFocusable(true);
    }

    public void setController(QuizController controller) {
        this.controller = controller;
    }

    public void updateView(Quiz quiz) {
        removeAll();
        switch (quiz.getState()) {
            case QUIZ:
                showQuiz(quiz);
                break;
            case PAUSE:
                showPauseScreen();
                break;
            case GAME_OVER:
                showGameOver(quiz);
                break;
            case VICTORY:
                showVictory(quiz);
                break;
        }
        revalidate();
        repaint();
        requestFocusInWindow();
    }

    private void showQuiz(Quiz quiz) {
        // Hovedpanel for spørsmål
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(getBackground());

        // Spørsmål øverst
        questionLabel.setText(quiz.getCurrentQuestionText());
        questionLabel.setFont(new Font("SansSerif", Font.BOLD, 24));
        questionLabel.setForeground(new Color(50, 50, 120));
        mainPanel.add(questionLabel, BorderLayout.NORTH);

        // Svarpanel
        JPanel answerPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        answerPanel.setBackground(getBackground());
        answerButtons = new JButton[4];
        String[] options = quiz.getCurrentAnswerOptions();
        for (int i = 0; i < options.length; i++) {
            JButton btn = new JButton(options[i]);
            styleAnswerButton(btn);
            int idx = i;
            btn.addActionListener(e -> controller.answer(idx));
            answerButtons[i] = btn;
            answerPanel.add(btn);
        }
        mainPanel.add(answerPanel, BorderLayout.CENTER);

        // Info panel 
        JPanel infoPanel = new JPanel(new BorderLayout());
        infoPanel.setBackground(getBackground());
        livesLabel.setText("Liv igjen: " + quiz.getLives());
        livesLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        infoPanel.add(livesLabel, BorderLayout.WEST);
        scoreLabel.setText("Poeng: " + quiz.getScore());
        scoreLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        scoreLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        infoPanel.add(scoreLabel, BorderLayout.EAST);
        mainPanel.add(infoPanel, BorderLayout.SOUTH);

        add(mainPanel, BorderLayout.CENTER);
    }

    private void showPauseScreen() {
        JPanel pausePanel = new JPanel(new GridLayout(3, 1, 10, 10));
        pausePanel.setBackground(new Color(245, 245, 255));
        pausePanel.add(label("PAUSE", 32, new Color(50, 50, 150)));
        pausePanel.add(label("Trykk F for å fortsette", 20, null));
        pausePanel.add(label("Trykk R for nytt / ESC for avslutt", 20, null));
        add(pausePanel, BorderLayout.CENTER);
    }

    private void showGameOver(Quiz quiz) {
        JPanel overPanel = new JPanel(new GridLayout(4, 1, 10, 10));
        overPanel.setBackground(new Color(255, 230, 230));
        overPanel.add(label("GAME OVER", 32, Color.RED));
        overPanel.add(label("Poeng: " + quiz.getScore(), 24, null));
        overPanel.add(label("Trykk R for nytt spill", 20, null));
        overPanel.add(label("ESC for å avslutte", 20, null));
        add(overPanel, BorderLayout.CENTER);
    }

    private void showVictory(Quiz quiz) {
        JPanel winPanel = new JPanel(new GridLayout(4, 1, 10, 10));
        winPanel.setBackground(new Color(230, 255, 230));
        winPanel.add(label("GRATULERER DU VANT!", 32, new Color(0, 128, 0)));
        winPanel.add(label("Poeng: " + quiz.getScore(), 24, null));
        winPanel.add(label("Trykk R for nytt spill", 20, null));
        winPanel.add(label("ESC for å avslutte", 20, null));
        add(winPanel, BorderLayout.CENTER);
    }


    // Hjelpe metode som gjør det enklere og ryddigere å lage JLabel objekter 
    private JLabel label(String text, int size, Color fg) {
        JLabel lbl = new JLabel(text, SwingConstants.CENTER);
        lbl.setFont(new Font("SansSerif", Font.BOLD, size));
        if (fg != null) lbl.setForeground(fg);
        return lbl;
    }

    private void styleAnswerButton(JButton btn) {
        btn.setFont(new Font("SansSerif", Font.PLAIN, 16));
        btn.setMargin(new Insets(5, 10, 5, 10));
        btn.setOpaque(true);
        btn.setContentAreaFilled(true);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setBackground(new Color(200, 220, 255));
        btn.setForeground(Color.BLACK);
    }

    public JButton[] getAnswerButtons() {
        return answerButtons;
    }

    public JFrame getParentWindow() {
        return (JFrame) SwingUtilities.getWindowAncestor(this);
    }
}
