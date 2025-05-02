package no.uib.inf101.quiz.model;

import java.util.List;

/**
 * Manages quiz progress, including questions, score, lives, and state
 *
 * Tracks the current question index, remaining lives, total score,
 * and allows answering, resetting, and pausing the quiz
 */

public class Quiz {
    private final List<Question> questions;
    private final ScoreCalculator scoreCalculator = new DefaultScoreCalculator();
    private int currentQuestionIndex;
    private int lives;
    private GameState state = GameState.QUIZ;
    private int score = 0;

    /**
     * Constructs a new Quiz with the given questions
     *
     * Initializes lives to 3, score to 0, and starts at question 1
     *
     * @param questions the list of questions, must not be null or empty
     * @throws IllegalArgumentException if questions is null or contains no items
     */
    public Quiz(List<Question> questions) {
        if (questions == null || questions.isEmpty()) {
            throw new IllegalArgumentException(
                    "Quizen må ha minst ett spørsmål");
        }
        this.questions = questions;
        this.currentQuestionIndex = 0;
        this.lives = 3;
    }

    /**
     * Returns the current question to present to the user
     *
     * @return the current Question
     */
    public Question getCurrentQuestion() {
        return questions.get(currentQuestionIndex);
    }

    /**
     * Records an answer for the current question
     *
     * If the quiz state is not QUIZ, no action is taken
     * Otherwise, updates score and lives based on correctness,
     * advances to the next question, and updates the game state
     *
     * @param index the user-selected answer index (0–3)
     * @return true if the answer was accepted and processed, false otherwise
     */
    public boolean answerCurrentQuestion(int index) {
        if (getState() != GameState.QUIZ) {
            return false;
        }
        Question current = getCurrentQuestion();
        boolean correct = (index == current.getCorrectAnswerIndex());
        score += scoreCalculator.calculateScore(
                current.getDifficulty(), correct);
        if (!correct) {
            lives--;
        }
        currentQuestionIndex++;
        updateState();
        return correct;
    }

    /**
     * Returns the correct answer index for the current question
     *
     * @return the correct index (0–3), or -1 if quiz is not in progress
     */
    public int getCorrectAnswerIndex() {
        if (getState() != GameState.QUIZ || isGameOver()) {
            return -1;
        }
        return getCurrentQuestion().getCorrectAnswerIndex();
    }

    /**
     * Updates the game state based on lives and question progress
     *
     * Sets state to GAME_OVER if no lives remain, VICTORY if all
     * questions answered, otherwise QUIZ.
     */
    public void updateState() {
        if (lives <= 0) {
            state = GameState.GAME_OVER;
        } else if (currentQuestionIndex >= questions.size()) {
            state = GameState.VICTORY;
        } else {
            state = GameState.QUIZ;
        }
    }

    /**
     * Checks if the quiz has ended, either by victory or game over
     *
     * @return true if no lives remain or all questions answered
     */
    public boolean isGameOver() {
        return lives <= 0 || currentQuestionIndex >= questions.size();
    }

    /**
     * Checks if the quiz was completed successfully
     *
     * @return true if all questions answered and at least one life remains
     */
    public boolean hasWon() {
        return currentQuestionIndex >= questions.size() && lives > 0;
    }

    /**
     * Toggles between QUIZ and PAUSE states
     *
     * If quiz is in progress, pauses it and if paused, resumes it
     */
    public void togglePause() {
        if (state == GameState.QUIZ) {
            state = GameState.PAUSE;
        } else if (state == GameState.PAUSE) {
            state = GameState.QUIZ;
        }
    }

    /**
     * Resets the quiz to its initial state.
     *
     * Sets current question to first, restores lives to 3,
     * resets score to 0, and state to QUIZ
     */
    public void reset() {
        this.currentQuestionIndex = 0;
        this.lives = 3;
        this.score = 0;
        this.state = GameState.QUIZ;
    }

    /**
     * Returns the text of the current question, or empty if game over
     *
     * @return current question text, or "" if no active question
     */
    public String getCurrentQuestionText() {
        return isGameOver() ? "" : getCurrentQuestion().getQuestionText();
    }

    /**
     * Returns the answer options for the current question
     *
     * @return array of options, or empty array if game over
     */
    public String[] getCurrentAnswerOptions() {
        return isGameOver() ? new String[0]
                : getCurrentQuestion().getOptions();
    }

    /**
     * Returns the current total score
     *
     * @return the accumulated score
     */
    public int getScore() {
        return score;
    }

    /**
     * Returns the remaining number of lives
     *
     * @return lives left
     */
    public int getLives() {
        return lives;
    }

    /**
     * Returns the 1-based number of the current question
     *
     * @return current question position (1–totalQuestions)
     */
    public int getCurrentQuestionNumber() {
        return currentQuestionIndex + 1;
    }

    /**
     * Returns the total number of questions in the quiz
     *
     * @return size of the question list
     */
    public int getTotalQuestions() {
        return questions.size();
    }

    /**
     * Returns the current game state.
     *
     * @return the GameState (QUIZ, PAUSE, VICTORY or GAME_OVER)
     */
    public GameState getState() {
        return state;
    }

    /**
     * Returns the list of all questions in their set order
     *
     * @return the original question list
     */
    public List<Question> getAllQuestions() {
        return questions;
    }

    /**
     * Replaces the question list and resets progress
     *
     * Clears existing questions, adds new list, and resets index,
     * lives, score, and state
     *
     * @param newQuestions the new questions list, must not be null or empty
     * @throws IllegalArgumentException if newQuestions is null or empty
     */
    public void setQuestions(List<Question> newQuestions) {
        if (newQuestions == null || newQuestions.isEmpty()) {
            throw new IllegalArgumentException(
                    "Liste over spørsmål kan ikke være tom");
        }
        this.questions.clear();
        this.questions.addAll(newQuestions);
        this.currentQuestionIndex = 0;
        this.lives = 3;
        this.score = 0;
        this.state = GameState.QUIZ;
    }
}
