package no.uib.inf101.quiz.controller;

import java.awt.Color;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.Timer;

import no.uib.inf101.quiz.model.GameState;
import no.uib.inf101.quiz.model.Quiz;
import no.uib.inf101.quiz.view.QuizPanel;

/**
 * Controller for managing quiz interactions between the model and view
 *
 * Handles user answers, updates view state, and controls quiz flow
 */
public class QuizController {
  private final Quiz quiz;
  private final QuizPanel view;

  /**
   * Creates a QuizController and initializes the view
   *
   * @param quiz the quiz model to control
   * @param view the quiz panel view to update
   */
  public QuizController(Quiz quiz, QuizPanel view) {
    this.quiz = quiz;
    this.view = view;
    view.setController(this);
    updateView();
  }

  /**
   * Handles an answer selection by the user
   *
   * If the quiz is not in progress, this method does nothing
   * Otherwise, it highlights the selected and correct buttons,
   * waits briefly, then records the answer and refreshes the view
   *
   * @param index the index of the selected answer button (0-based)
   * @throws ArrayIndexOutOfBoundsException if index is out of range
   */
  public void answer(int index) {
    if (quiz.getState() != GameState.QUIZ) return;
    int correct = quiz.getCurrentQuestion().getCorrectAnswerIndex();
    JButton[] btns = view.getAnswerButtons();
    if (index == correct) {
      btns[index].setBackground(Color.GREEN);
    } else {
      btns[index].setBackground(Color.RED);
      btns[correct].setBackground(Color.GREEN);
    }
    new Timer(800, e -> {
      ((Timer) e.getSource()).stop();
      quiz.answerCurrentQuestion(index);
      updateView();
    }).start();
  }

  /**
   * Updates the view to reflect the current quiz state
   *
   * Clears existing action listeners, resets button colors,
   * and attaches new listeners for user input.
   */
  public void updateView() {
    view.updateView(quiz);
    JButton[] btns = view.getAnswerButtons();
    for (int i = 0; i < btns.length; i++) {
      final int idx = i;
      JButton b = btns[i];
      if (b != null) {
        for (ActionListener L : b.getActionListeners()) {
          b.removeActionListener(L);
        }
        b.setBackground(new Color(200, 220, 255));
        b.addActionListener(e -> answer(idx));
      }
    }
  }

  /**
   * Returns the quiz model controlled by this controller
   *
   * @return the Quiz instance
   */
  public Quiz getQuiz() {
    return quiz;
  }

  /**
   * Restarts the quiz application
   *
   * Disposes the current window and opens a new start controller
   * Side effect: the current quiz window is closed, and a new
   * start screen is displayed
   */
  public void restart() {
    view.getParentWindow().dispose();
    new StartController();
  }
}
