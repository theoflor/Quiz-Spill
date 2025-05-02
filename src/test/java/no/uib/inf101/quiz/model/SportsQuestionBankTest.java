package no.uib.inf101.quiz.model;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class SportsQuestionBankTest {

    @Test
    public void testGetAllQuestionsReturnsExpectedAmount() {
        SportsQuestionBank bank = new SportsQuestionBank();
        List<Question> all = bank.getAllQuestions();
        assertNotNull(all);
        assertEquals(30, all.size(), "Sportsbanken skal inneholde 30 spørsmål");
    }

    @Test
    public void testGetRandomQuestionsDoesNotExceedRequested() {
        QuestionBank bank = new SportsQuestionBank();
        int requested = 5;
        List<Question> random = bank.getRandomQuestions(requested);
        assertNotNull(random, "getRandomQuestions skal ikke returnere null");
        assertTrue(random.size() <= requested,
                "Skal ikke returnere flere spørsmål enn forespurt");
    }

}
