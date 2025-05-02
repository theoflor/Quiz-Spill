package no.uib.inf101.quiz.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class GameStateTest {

    @Test
    public void testValueOfReturnsCorrectEnum() {
        assertEquals(GameState.QUIZ, GameState.valueOf("QUIZ"));
        assertEquals(GameState.PAUSE, GameState.valueOf("PAUSE"));
    }

    @Test
    public void testToStringReturnsName() {
        assertEquals("QUIZ", GameState.QUIZ.toString());
        assertEquals("VICTORY", GameState.VICTORY.toString());
    }

}
