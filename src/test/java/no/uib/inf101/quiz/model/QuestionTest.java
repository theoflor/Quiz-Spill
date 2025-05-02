package no.uib.inf101.quiz.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class QuestionTest {

    @Test
    public void testConstructorValidData() {
        Question q = new Question("Hva er 2+2?",
                new String[] { "3", "4", "5", "6" }, 1, Difficulty.EASY);
        assertEquals("Hva er 2+2?", q.getQuestionText());
        assertEquals(4, q.getOptions().length);
        assertEquals(1, q.getCorrectAnswerIndex());
        assertEquals(Difficulty.EASY, q.getDifficulty());
    }

    @Test
    public void testThrowsExceptionForInvalidOptionsLength() {
        Exception exception = assertThrows(IllegalArgumentException.class,
                () -> new Question("Feil antall alternativer", new String[] { "A", "B", "C" }, 0, Difficulty.MEDIUM));
        assertTrue(exception.getMessage().contains("4 svaralternativer"));
    }

    @Test
    public void testThrowsExceptionForInvalidCorrectIndex() {
        Exception exception = assertThrows(IllegalArgumentException.class, () ->
                new Question("Feil indeks", new String[]{"A", "B", "C", "D"}, 4, Difficulty.MEDIUM)
        );
        assertTrue(exception.getMessage().contains("utenfor gyldig område"));
    }
}
