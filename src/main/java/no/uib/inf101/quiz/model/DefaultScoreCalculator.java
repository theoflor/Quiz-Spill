package no.uib.inf101.quiz.model;



/**
 * Default implementation of ScoreCalculator that awards points based
 * on question difficulty and answer correctness
 *
 * EASY: +10 for correct, –10 for incorrect
 * MEDIUM:+20 for correct, –5  for incorrect
 * HARD: +30 for correct, –1  for incorrect
 */
public class DefaultScoreCalculator implements ScoreCalculator {

    @Override
    public int calculateScore(Difficulty difficulty, boolean correct) {
        if (difficulty == Difficulty.EASY) {
            if (correct)
                return 10;
            else
                return -10;
        } else if (difficulty == Difficulty.MEDIUM) {
            if (correct)
                return 20;
            else
                return -5;
        } else if (difficulty == Difficulty.HARD) {
            if (correct)
                return 30;
            else
                return -1;
        } else {
            return 0; 
        }
    }
}
