package no.uib.inf101.quiz.model;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class HistoryQuestionBankTest {

    @Test
    public void testGetAllQuestionsNotEmpty() {
        QuestionBank bank = new HistoryQuestionBank();
        List<Question> all = bank.getAllQuestions();
        assertNotNull(all, "getAllQuestions skal ikke returnere null");
        assertFalse(all.isEmpty(), "HistoryQuestionBank skal inneholde spørsmål");
    }

    @Test
    public void testGetRandomQuestionsDoesNotExceedRequested() {
        QuestionBank bank = new HistoryQuestionBank();
        int requested = 5;
        List<Question> random = bank.getRandomQuestions(requested);
        assertNotNull(random, "getRandomQuestions skal ikke returnere null");
        assertTrue(random.size() <= requested,
                   "Skal ikke returnere flere spørsmål enn forespurt");
    }
    
}


