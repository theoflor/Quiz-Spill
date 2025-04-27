package no.uib.inf101.quiz.model;

public interface GameMode {
    
    void init(Quiz quiz);
    void prepareNext(Quiz quiz);
    boolean isOver(Quiz quiz);
    String getDisplayName();
}
