package no.uib.inf101.quiz.view;

import java.awt.BorderLayout;

import javax.swing.JFrame;

import no.uib.inf101.quiz.controller.QuizController;
import no.uib.inf101.quiz.controller.QuizInputController;
import no.uib.inf101.quiz.model.Quiz;

/**
 * A full-screen window that hosts the quiz UI
 *
 * Initializes the quiz panel, controllers, and window properties
 * before displaying the quiz to the user
 */

public class QuizGUI extends JFrame {

  /**
   * Constructs and displays the quiz GUI
   *
   * Sets up the layout, attaches the QuizPanel and its controllers,
   * configures full-screen mode, and makes the window visible.
   *
   * @param quiz the Quiz model to be shown in this GUI
   */
  public QuizGUI(Quiz quiz) {
    super("Quiz");
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLayout(new BorderLayout());

    QuizPanel quizPanel = new QuizPanel();
    QuizController controller = new QuizController(quiz, quizPanel);
    QuizInputController inputController = new QuizInputController(controller, quizPanel);

    quizPanel.setFocusable(true);
    quizPanel.requestFocusInWindow();
    quizPanel.addKeyListener(inputController);
    add(quizPanel, BorderLayout.CENTER);

    setExtendedState(JFrame.MAXIMIZED_BOTH);
    setUndecorated(true);
    setLocationRelativeTo(null);
    setVisible(true);

    controller.updateView();
  }
}
