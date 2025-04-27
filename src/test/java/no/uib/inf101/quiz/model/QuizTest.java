package no.uib.inf101.quiz.model;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class QuizTest {

    private Quiz quiz;

    @BeforeEach
    public void setUp() {
        List<Question> questions = new ArrayList<>();
        for (int i = 1; i <= 10; i++) {
            questions.add(new Question(
                    "Spørsmål " + i,
                    new String[] { "A", "B", "C", "D" },
                    0,
                    Difficulty.EASY));
        }
        System.out.println(questions.size());
        quiz = new Quiz(questions);
    }

    /* @BeforeEach
    public void setUp() {
        Question q1 = new Question("Hva er 2+2?", new String[]{"3", "4", "5", "6"}, 1, Difficulty.EASY);
        Question q2 = new Question("Hovedstad i Norge?", new String[]{"Bergen", "Trondheim", "Oslo", "Stavanger"}, 2, Difficulty.EASY);
        quiz = new Quiz(List.of(q1, q2));
    } */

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

    
}
