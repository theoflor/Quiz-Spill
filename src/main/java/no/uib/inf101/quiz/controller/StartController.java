package no.uib.inf101.quiz.controller;

import java.awt.event.ActionEvent;
import java.util.List;

import javax.swing.JButton;

import no.uib.inf101.quiz.model.Difficulty;
import no.uib.inf101.quiz.model.HistoryQuestionBank;
import no.uib.inf101.quiz.model.NewsQuestionBank;
import no.uib.inf101.quiz.model.Question;
import no.uib.inf101.quiz.model.QuestionBank;
import no.uib.inf101.quiz.model.Quiz;
import no.uib.inf101.quiz.model.SportsQuestionBank;
import no.uib.inf101.quiz.view.QuizGUI;
import no.uib.inf101.quiz.view.StartScreen;

/**
 * Controller for the start screen, handling category and difficulty
 * selection to initialize a new quiz
 */
public class StartController {
  private final StartScreen view;
  private QuestionBank selectedBank;
  private Difficulty selectedDifficulty;

  /**
   * Creates the start controller and displays category options
   */
  public StartController() {
    view = new StartScreen();
    view.showCategoryOptions(
      e -> categoryChosen(new SportsQuestionBank()),
      e -> categoryChosen(new NewsQuestionBank()),
      e -> categoryChosen(new HistoryQuestionBank())
    );
  }

  private void categoryChosen(QuestionBank bank) {
    selectedBank = bank;
    view.showDifficultyOptions(this::difficultyChosen);
  }

  private void difficultyChosen(ActionEvent e) {
    String cmd = ((JButton) e.getSource()).getActionCommand();
    switch (cmd) {
      case "Lett"      -> selectedDifficulty = Difficulty.EASY;
      case "Medium"    -> selectedDifficulty = Difficulty.MEDIUM;
      case "Vanskelig" -> selectedDifficulty = Difficulty.HARD;
    }
    List<Question> questions = selectedBank.getAllQuestions().stream()
      .filter(q -> q.getDifficulty() == selectedDifficulty)
      .limit(10)
      .toList();

    Quiz quiz = new Quiz(questions);
    new QuizGUI(quiz);
    view.dispose();
  }
}
