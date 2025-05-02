package no.uib.inf101.quiz.model;

import java.util.List;

/**
 * Defines the contract for a source of quiz questions.
 * Implementations provide methods to retrieve either a random subset
 * or the full list of questions
 */

public interface QuestionBank {

  /**
   * Returns a randomized list of questions
   *
   * @param numberOfQuestions the maximum number of questions to return
   * @return a list of randomly selected questions, up to the specified size
   */
  List<Question> getRandomQuestions(int numberOfQuestions);

  /**
   * Returns all available questions in their default order
   *
   * @return the complete list of questions
   */
  List<Question> getAllQuestions();

}
