package no.uib.inf101.quiz.model;

/**
 * Defines the difficulty levels for quiz questions.
 *
 * - EASY: simple questions with minimal penalty for incorrect answers
 * - MEDIUM: moderate questions with balanced scoring
 * - HARD: challenging questions with high reward but low penalty
 */
public enum Difficulty {
  /** Simple questions with basic content. */
  EASY,
  /** Questions of moderate difficulty and complexity. */
  MEDIUM,
  /** Challenging questions with advanced content. */
  HARD;
}
