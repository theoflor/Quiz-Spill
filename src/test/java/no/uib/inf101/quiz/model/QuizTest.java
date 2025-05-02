package no.uib.inf101.quiz.model;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class QuizTest {

    private Quiz quiz;

    @BeforeEach
    public void setUp() {
        Question q1 = new Question("Hva er 2+2?", new String[] { "3", "4", "5", "6" },
                1, Difficulty.EASY);
        Question q2 = new Question("Hovedstad i Norge?", new String[] { "Bergen",
                "Trondheim", "Oslo", "Stavanger" }, 2, Difficulty.EASY);
        quiz = new Quiz(List.of(q1, q2));
    }

    @Test
    public void testTogglePause() {
        assertEquals(GameState.QUIZ, quiz.getState());
        quiz.togglePause();
        assertEquals(GameState.PAUSE, quiz.getState());
        quiz.togglePause();
        assertEquals(GameState.QUIZ, quiz.getState());
    }

    @Test
    public void testQuizStartWithCorrectLivesAndScore() {
        assertEquals(3, quiz.getLives());
        assertEquals(0, quiz.getScore());
        assertEquals(GameState.QUIZ, quiz.getState());
    }

    @Test
    public void testResetResetsGame() {
        int correct = quiz.getCurrentQuestion().getCorrectAnswerIndex();
        quiz.answerCurrentQuestion(correct);
        quiz.reset();

        assertEquals(3, quiz.getLives());
        assertEquals(0, quiz.getScore());
        assertEquals(GameState.QUIZ, quiz.getState());
        assertEquals(1, quiz.getCurrentQuestionNumber());
    }

    @Test
    public void testInitialState() {
        assertEquals(3, quiz.getLives());
        assertEquals(0, quiz.getScore());
        assertEquals(GameState.QUIZ, quiz.getState());
        assertEquals(1, quiz.getCurrentQuestionNumber());
    }

    @Test
    public void testCorrectAnswerIncreasesScore() {
        boolean result = quiz.answerCurrentQuestion(1);
        assertEquals(true, result);
        assertEquals(10, quiz.getScore());
    }

    @Test
    public void testHasWonAfterCorrectAnswers() {
        quiz.answerCurrentQuestion(1); // riktig
        quiz.answerCurrentQuestion(2); // riktig
        assertTrue(quiz.hasWon(), "Spilleren skal ha vunnet etter alle riktige svar");
        assertEquals(GameState.VICTORY, quiz.getState());
    }

    /*
     * Må lage tre spørsmål for denne testen da an har tre liv før spillet går over
     * i Game over state
     */
    @Test
    public void testGameOverAfterThreeIncorrectAnswers() {
        Quiz customQuiz = new Quiz(List.of(
                new Question("1", new String[] { "A", "B", "C", "D" }, 1, Difficulty.EASY),
                new Question("2", new String[] { "A", "B", "C", "D" }, 1, Difficulty.EASY),
                new Question("3", new String[] { "A", "B", "C", "D" }, 1, Difficulty.EASY)));

        // Feil svar (0 er feil i alle tilfeller her)
        customQuiz.answerCurrentQuestion(0);
        customQuiz.answerCurrentQuestion(0);
        customQuiz.answerCurrentQuestion(0);

        assertEquals(0, customQuiz.getLives());
        assertEquals(GameState.GAME_OVER, customQuiz.getState());
    }

    @Test
    public void testGetAllQuestionsReturnsCorrectSize() {
        assertEquals(2, quiz.getAllQuestions().size());
    }

    @Test
    public void testGetTotalQuestions() {
        assertEquals(2, quiz.getTotalQuestions());
    }

    @Test
    public void testGetCorrectAnswerIndexReturnsMinus1IfGameOver() {
        quiz.answerCurrentQuestion(1);
        quiz.answerCurrentQuestion(2); // Slutt på spørsmål

        assertEquals(-1, quiz.getCorrectAnswerIndex());
    }

    @Test
    public void testGetCurrentQuestionTextReturnsEmptyWhenGameOver() {
        quiz.answerCurrentQuestion(1);
        quiz.answerCurrentQuestion(2); // nå er det over
        assertEquals("", quiz.getCurrentQuestionText());
    }

}
