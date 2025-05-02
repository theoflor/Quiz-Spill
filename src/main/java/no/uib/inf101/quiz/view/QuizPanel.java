package no.uib.inf101.quiz.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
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
 * A panel that displays the quiz interface and adapts its layout
 * according to the quiz's current GameState.
 */
public class QuizPanel extends JPanel {
  private QuizController controller;
  private JButton[] answerButtons = new JButton[4];
  private final JLabel questionLabel = new JLabel("", SwingConstants.CENTER);
  private final JLabel livesLabel    = new JLabel();
  private final JLabel scoreLabel    = new JLabel();

  /**
   * Constructs the QuizPanel with its default layout, borders,
   * and background color
   */
  public QuizPanel() {
    setLayout(new BorderLayout(10, 10));
    setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
    setBackground(new Color(240, 240, 255));
    setFocusable(true);
  }

  /**
   * Sets the controller responsible for handling user actions
   *
   * @param controller the QuizController to handle answers and events
   */
  public void setController(QuizController controller) {
    this.controller = controller;
  }

  /**
   * Updates the panel's contents based on the quiz state
   *
   * Removes all components and shows the appropriate screen
   * for QUIZ, PAUSE, GAME_OVER, or VICTORY
   *
   * @param quiz the Quiz model providing state and data
   */
  public void updateView(Quiz quiz) {
    removeAll();
    switch (quiz.getState()) {
      case QUIZ      -> showQuiz(quiz);
      case PAUSE     -> showPauseScreen();
      case GAME_OVER -> showGameOver(quiz);
      case VICTORY   -> showVictory(quiz);
    }
    revalidate();
    repaint();
    requestFocusInWindow();
  }

  /**
   * Returns the currently displayed answer buttons
   *
   * @return an array of JButtons for the answer options
   */
  public JButton[] getAnswerButtons() {
    return answerButtons;
  }

  /**
   * Returns the JFrame that contains this panel
   *
   * @return the parent window as a JFrame
   */
  public JFrame getParentWindow() {
    return (JFrame) SwingUtilities.getWindowAncestor(this);
  }

  // Private helper methods for rendering each state

  private void showQuiz(Quiz quiz) {
    JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
    mainPanel.setBackground(getBackground());

    JPanel topPanel = new JPanel(new GridLayout(2, 1));
    topPanel.setOpaque(false);
    JLabel progressLabel = new JLabel(
      "Spørsmål " + quiz.getCurrentQuestionNumber()
      + " av " + quiz.getTotalQuestions(),
      SwingConstants.CENTER
    );
    progressLabel.setFont(new Font("SansSerif", Font.PLAIN, 16));
    progressLabel.setForeground(new Color(80, 80, 120));

    questionLabel.setText(quiz.getCurrentQuestionText());
    questionLabel.setFont(new Font("SansSerif", Font.BOLD, 32));
    questionLabel.setForeground(new Color(40, 40, 100));
    topPanel.add(progressLabel);
    topPanel.add(questionLabel);
    mainPanel.add(topPanel, BorderLayout.NORTH);

    JPanel answerPanel = new JPanel(new GridLayout(2, 2, 10, 10));
    answerPanel.setBackground(mainPanel.getBackground());
    answerButtons = new JButton[4];
    String[] options = quiz.getCurrentAnswerOptions();
    for (int i = 0; i < options.length; i++) {
      JButton btn = new JButton("  " + options[i] + "  ");
      btn.setFont(new Font("SansSerif", Font.PLAIN, 30));
      btn.setMargin(new Insets(4, 8, 4, 8));
      btn.setPreferredSize(new Dimension(200, 40));
      styleAnswerButton(btn);
      final int idx = i;
      btn.addActionListener(e -> controller.answer(idx));
      answerButtons[i] = btn;
      answerPanel.add(btn);
    }
    mainPanel.add(answerPanel, BorderLayout.CENTER);

    JPanel infoPanel = new JPanel(new BorderLayout());
    infoPanel.setBackground(mainPanel.getBackground());
    livesLabel.setText("Liv igjen: " + quiz.getLives());
    livesLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
    infoPanel.add(livesLabel, BorderLayout.WEST);
    scoreLabel.setText("Poeng: " + quiz.getScore());
    scoreLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
    scoreLabel.setHorizontalAlignment(SwingConstants.RIGHT);
    infoPanel.add(scoreLabel, BorderLayout.EAST);
    mainPanel.add(infoPanel, BorderLayout.SOUTH);

    add(mainPanel, BorderLayout.CENTER);
  }

  private void showPauseScreen() {
    JPanel pausePanel = new JPanel(new GridLayout(4, 1, 20, 20));
    pausePanel.setBackground(new Color(230, 230, 255));
    pausePanel.setBorder(BorderFactory.createLineBorder(new Color(50, 50, 150), 4));
    pausePanel.add(label("PAUSE", 36, new Color(50, 50, 150)));
    pausePanel.add(label("Poeng: " + controller.getQuiz().getScore(), 24, new Color(80, 80, 120)));
    pausePanel.add(label("Trykk F for å fortsette", 20, new Color(60, 60, 60)));
    pausePanel.add(label("Trykk R for nytt spill / ESC for avslutte hele spillet", 20, new Color(60, 60, 60)));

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
    JPanel winPanel = new JPanel(new GridLayout(5, 1, 10, 10));
    winPanel.setBackground(new Color(230, 255, 230));
    winPanel.add(label("GRATULERER DU VANT!", 32, new Color(0, 128, 0)));
    winPanel.add(label("Poeng: " + quiz.getScore(), 24, null));
    if (quiz.getScore() >= 300) {
      winPanel.add(label("Du klarte maks poeng!", 20, new Color(0, 100, 0)));
    }
    winPanel.add(label("Trykk R for nytt spill", 20, null));
    winPanel.add(label("ESC for å avslutte", 20, null));
    add(winPanel, BorderLayout.CENTER);
  }

  // Helper methods

  private JLabel label(String text, int size, Color fg) {
    JLabel lbl = new JLabel(text, SwingConstants.CENTER);
    lbl.setFont(new Font("SansSerif", Font.BOLD, size));
    if (fg != null) lbl.setForeground(fg);
    return lbl;
  }

  private void styleAnswerButton(JButton btn) {
    btn.setOpaque(true);
    btn.setContentAreaFilled(true);
    btn.setBorderPainted(false);
    btn.setFocusPainted(false);
    btn.setBackground(new Color(200, 220, 255));
    btn.setForeground(Color.BLACK);
  }
}
