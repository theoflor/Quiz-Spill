package no.uib.inf101.quiz.controller;

import java.awt.Color;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.Timer;

import no.uib.inf101.quiz.model.GameState; 
import no.uib.inf101.quiz.model.Quiz;
import no.uib.inf101.quiz.view.QuizPanel;

public class QuizController {
    private final Quiz quiz;
    private final QuizPanel view;

    public QuizController(Quiz quiz, QuizPanel view) {
        this.quiz = quiz;
        this.view = view;
        view.setController(this);
        updateView();
    }

    public void answer(int index) {
        if (quiz.getState() != GameState.QUIZ) return;
        int correct = quiz.getCurrentQuestion().getCorrectAnswerIndex();
        JButton[] btns = view.getAnswerButtons();
        if (index == correct) {
            btns[index].setBackground(Color.GREEN);
        } else {
            btns[index].setBackground(Color.RED);
            btns[correct].setBackground(Color.GREEN);
        }
        new Timer(800, e -> {
            ((Timer)e.getSource()).stop();
            quiz.answerCurrentQuestion(index);
            updateView();
        }).start();
    }

    public void updateView() {
        view.updateView(quiz);
        JButton[] btns = view.getAnswerButtons();
        for (int i = 0; i < btns.length; i++) {
            final int idx = i;
            JButton b = btns[i];
            if (b != null) {
                for (ActionListener L : b.getActionListeners()) {
                    b.removeActionListener(L);
                }
                b.setBackground(new Color(200, 220, 255));
                b.addActionListener(e -> answer(idx));
            }
        }
    }

    public Quiz getQuiz() {
        return quiz;
    }

    public void restart() {
        view.getParentWindow().dispose();
        new StartController();
    }
}
