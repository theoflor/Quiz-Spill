package no.uib.inf101.quiz.model;

/**
 * Represents the current state of the quiz.
 *
 * - QUIZ: the quiz is in progress
 * - GAME_OVER: the quiz has ended unsuccessfully
 * - VICTORY: the quiz has been completed successfully
 * - PAUSE: the quiz is currently paused
 */

public enum GameState {
    /** The quiz is in progress */
    QUIZ,

    /** The quiz has ended without success */
    GAME_OVER,

    /** The quiz has been completed successfully */
    VICTORY,

    /** The quiz is currently paused */
    PAUSE
}
