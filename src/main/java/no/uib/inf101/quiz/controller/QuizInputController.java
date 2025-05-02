package no.uib.inf101.quiz.controller;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import no.uib.inf101.quiz.model.GameState;
import no.uib.inf101.quiz.model.Quiz;
import no.uib.inf101.quiz.view.QuizPanel;

/**
 * Controls keyboard input for the quiz, mapping key events to quiz
 * actions such as pause, restart, and exit
 */
public class QuizInputController implements KeyListener {
  private final QuizController controller;
  private final QuizPanel view;
  private final Quiz quiz;

  /**
   * Creates a QuizInputController with the given quiz controller and view
   *
   * @param controller the QuizController managing the quiz
   * @param view the QuizPanel view to update on key events
   */

  public QuizInputController(QuizController controller, QuizPanel view) {
    this.controller = controller;
    this.view = view;
    this.quiz = controller.getQuiz();
  }

  @Override
  public void keyPressed(KeyEvent e) {
    int key = e.getKeyCode();
    GameState state = quiz.getState();

    switch (key) {
      case KeyEvent.VK_P, KeyEvent.VK_F -> {
        if (state == GameState.QUIZ || state == GameState.PAUSE) {
          quiz.togglePause();
          controller.updateView();
        }
      }
      case KeyEvent.VK_R -> {
        if (state == GameState.PAUSE
            || state == GameState.GAME_OVER
            || state == GameState.VICTORY) {
          controller.restart();
        }
      }
      case KeyEvent.VK_ESCAPE -> System.exit(0);
    }
  }

  @Override
  public void keyTyped(KeyEvent e) {}  

  @Override
  public void keyReleased(KeyEvent e) {}
}
