package no.uib.inf101.quiz.model;

import javax.swing.Timer;

public class TimedMode implements GameMode {
    private final int secondsPerQuestion;
    private Timer timer;

    public TimedMode(int secondsPerQuestion) {
        this.secondsPerQuestion = secondsPerQuestion;
    }

    @Override
    public void init(Quiz quiz) {
    }

    @Override
    public void prepareNext(Quiz quiz) {
        if (timer != null) timer.stop();
        timer = new Timer(secondsPerQuestion * 1000, e -> {
            quiz.answerCurrentQuestion(-1); 
        });
        timer.setRepeats(false);
        timer.start();
    }

    @Override
    public boolean isOver(Quiz quiz) {
        return quiz.isGameOver();
    }

    @Override
    public String getDisplayName() {
        return "På tid (" + secondsPerQuestion + "s)";
    }
}


