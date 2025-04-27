package no.uib.inf101.quiz.model;

import java.util.List;

public class Quiz  {
    private final List<Question> questions;
    private int currentQuestionIndex;
    private int lives;
    private GameState state = GameState.QUIZ;
    private int score = 0;

    public Quiz(List<Question> questions) {
        if (questions.isEmpty()) {
            throw new IllegalArgumentException("Quizen må ha minst ett spørsmål");
        }
        
        this.questions = questions;
        this.currentQuestionIndex = 0;
        this.lives = 3;
    }

    public Question getCurrentQuestion() {
        return questions.get(currentQuestionIndex);
    }

    public boolean answerCurrentQuestion(int index) {
        if (getState() != GameState.QUIZ) {
            return false;
        }

        boolean correct = (index == getCurrentQuestion().getCorrectAnswerIndex());

        if (correct) {
            score += getCurrentQuestion().getDifficulty().getPoints();
        } else {
            lives--;
        }

        currentQuestionIndex++;
        updateState();

        return correct;
    }

    public int getCorrectAnswerIndex() {
        if (getState() != GameState.QUIZ || isGameOver()) return -1;
        return getCurrentQuestion().getCorrectAnswerIndex();
    }

    public void updateState() {
        if (lives <= 0) {
            state = GameState.GAME_OVER;
        } else if (currentQuestionIndex >= questions.size()) {
            state = GameState.VICTORY;
        } else {
            state = GameState.QUIZ;
        }
    }

    public boolean isGameOver() {
        return lives <= 0 || currentQuestionIndex >= questions.size();
    }

    public boolean hasWon() {
        return currentQuestionIndex >= questions.size() && lives > 0;
    }

    public void togglePause() {
        if (state == GameState.QUIZ) {
            state = GameState.PAUSE;
        } else if (state == GameState.PAUSE) {
            state = GameState.QUIZ;
        }
    }

    public void reset() {
        this.currentQuestionIndex = 0;
        this.lives = 3;
        this.score = 0;
        this.state = GameState.QUIZ;
    }

    public String getCurrentQuestionText() {
        return isGameOver() ? "" : getCurrentQuestion().getQuestionText();
    }

    public String[] getCurrentAnswerOptions() {
        return isGameOver() ? new String[0] : getCurrentQuestion().getOptions();
    }

    public int getScore() {
        return score;
    }

    public int getLives() {
        return lives;
    }

    public int getCurrentQuestionNumber() {
        return currentQuestionIndex + 1;
    }

    public int getTotalQuestions() {
        return questions.size();
    }

    public GameState getState() {
        return state;
    }

    public List<Question> getAllQuestions() {
        return questions;
    }

    public void setQuestions(List<Question> newQuestions) {
        this.questions.clear();
        this.questions.addAll(newQuestions);
        this.currentQuestionIndex = 0;
        this.lives = 3;
        this.score = 0;
        this.state = GameState.QUIZ;
    }
}
