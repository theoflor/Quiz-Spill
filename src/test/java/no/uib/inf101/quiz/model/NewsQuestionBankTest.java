package no.uib.inf101.quiz.model;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class NewsQuestionBankTest {

     @Test
    public void testGetAllQuestionsNotEmpty() {
        NewsQuestionBank bank = new NewsQuestionBank();
        List<Question> all = bank.getAllQuestions();
        assertNotNull(all);
        assertFalse(all.isEmpty(), "Nyhetsbanken må ikke være tom");
    }

    @Test
    public void testGetRandomQuestionsDoesNotExceedRequested() {
        NewsQuestionBank bank = new NewsQuestionBank();
        int requested = 5;
        List<Question> random = bank.getRandomQuestions(requested);
        assertNotNull(random);
        assertTrue(random.size() <= requested,
                   "Skal ikke returnere flere enn forespurt");
    }
    
}
