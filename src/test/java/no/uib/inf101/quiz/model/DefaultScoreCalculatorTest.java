package no.uib.inf101.quiz.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class DefaultScoreCalculatorTest {
     private ScoreCalculator calc;

    @BeforeEach
    void setUp() {
        calc = new DefaultScoreCalculator();
    }

    @Test
    void easyCorrectGives10() {
        assertEquals(10, calc.calculateScore(Difficulty.EASY, true));
    }

    @Test
    void easyIncorrectGivesMinus10() {
        assertEquals(-10, calc.calculateScore(Difficulty.EASY, false));
    }

    @Test
    void mediumCorrectGives20() {
        assertEquals(20, calc.calculateScore(Difficulty.MEDIUM, true));
    }

    @Test
    void mediumIncorrectGivesMinus5() {
        assertEquals(-5, calc.calculateScore(Difficulty.MEDIUM, false));
    }

    @Test
    void hardCorrectGives30() {
        assertEquals(30, calc.calculateScore(Difficulty.HARD, true));
    }

    @Test
    void hardIncorrectGivesMinus1() {
        assertEquals(-1, calc.calculateScore(Difficulty.HARD, false));
    }

}
