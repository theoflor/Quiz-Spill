// src/main/java/no/uib/inf101/quiz/model/Question.java
package no.uib.inf101.quiz.model;

public class Question {
    private final String questionText;
    private final String[] options;
    private final int correctAnswerIndex;
    private final Difficulty difficulty;

    public Question(String questionText, String[] options, int correctAnswerIndex, Difficulty difficulty) {
        if (options == null || options.length != 4) {
            throw new IllegalArgumentException("Skal være nøyaktig 4 svaralternativer");
        }
        if (correctAnswerIndex < 0 || correctAnswerIndex >= options.length) {
            throw new IllegalArgumentException("Riktig svar-indeks er utenfor gyldig område");
        }
        this.questionText = questionText;
        this.options = options.clone();
        this.correctAnswerIndex = correctAnswerIndex;
        this.difficulty = difficulty;
    }

    public String getQuestionText() {
        return questionText;
    }

    public String[] getOptions() {
        return options.clone();
    }

    public int getCorrectAnswerIndex() {
        return correctAnswerIndex;
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }
}
