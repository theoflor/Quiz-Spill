package no.uib.inf101.quiz.model;

public class CategoryMode implements GameMode {

    @Override
    public void init(Quiz quiz) {
        // Ingen forandring av rekkefølge eller filtrering —
        // quizen har allerede fått de spørsmålene du hentet i StartController.
    }

    @Override
    public void prepareNext(Quiz quiz) {
        // Ingen per-spørsmål logikk — QuizPanel.updateView() og Quiz.answerCurrentQuestion() tar seg av flyten.
    }

    @Override
    public boolean isOver(Quiz quiz) {
        // Bruk den vanlige GameState‑sjekken
        return quiz.getState() == GameState.GAME_OVER
            || quiz.getState() == GameState.VICTORY;
    }

    @Override
    public String getDisplayName() {
        return "Standard";
    }
}
