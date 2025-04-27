package no.uib.inf101.quiz.model;

import java.util.List;

public interface QuestionBank {
    List<Question> getRandomQuestions(int numberOfQuestions);

    List<Question> getAllQuestions();
}
