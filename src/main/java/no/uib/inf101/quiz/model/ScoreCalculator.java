package no.uib.inf101.quiz.model;

/**
 * Calculates the score change for a quiz question based on its difficulty
 * and whether the answer was correct
 */
public interface ScoreCalculator {

  /**
   * Calculates the score delta for a single question
   *
   * @param difficulty the difficulty level of the question, must not be null
   * @param correct     true if the answer was correct, false otherwise
   * @return the number of points to add (positive) or subtract (negative)
   */
  int calculateScore(Difficulty difficulty, boolean correct);

}
