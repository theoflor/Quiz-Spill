package no.uib.inf101.quiz.model;

public enum Difficulty {
    EASY,
    MEDIUM,
    HARD;

    public int getPoints() {
        return switch (this) {
            case EASY -> 10;
            case MEDIUM -> 20;
            case HARD -> 30;
        };
    }
}
