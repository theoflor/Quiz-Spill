package no.uib.inf101.quiz.model;

/**
 * Represents an immutable quiz question, including its text, answer
 * options, the index of the correct answer, and its difficulty level
 */

public class Question {
    private final String questionText;
    private final String[] options;
    private final int correctAnswerIndex;
    private final Difficulty difficulty;

    /**
     * Constructs a new Question instance
     *
     * @param questionText       the text of the question, must not be null
     * @param options            an array of exactly four answer options
     * @param correctAnswerIndex the index (0–3) of the correct option
     * @param difficulty         the difficulty level of the question, must not be
     *                           null
     * @throws IllegalArgumentException if options is null or length is not 4, or if
     *                                  correctAnswerIndex is outside
     *                                  0–options.length-1
     */

    public Question(String questionText, String[] options,
            int correctAnswerIndex, Difficulty difficulty) {
        if (options == null || options.length != 4) {
            throw new IllegalArgumentException(
                    "Skal være nøyaktig 4 svaralternativer");
        }
        if (correctAnswerIndex < 0
                || correctAnswerIndex >= options.length) {
            throw new IllegalArgumentException(
                    "Riktig svar-indeks er utenfor gyldig område");
        }
        this.questionText = questionText;
        this.options = options.clone();
        this.correctAnswerIndex = correctAnswerIndex;
        this.difficulty = difficulty;
    }

    /**
     * Returns the question text
     *
     * @return the question prompt
     */
    public String getQuestionText() {
        return questionText;
    }

    /**
     * Returns a copy of the answer options
     *
     * @return a new array of four answer strings
     */
    public String[] getOptions() {
        return options.clone();
    }

    /**
     * Returns the index of the correct answer
     *
     * @return the correct answer index (0–3)
     */
    public int getCorrectAnswerIndex() {
        return correctAnswerIndex;
    }

    /**
     * Returns the difficulty level of this question
     *
     * @return the question's Difficulty
     */
    public Difficulty getDifficulty() {
        return difficulty;
    }
}
