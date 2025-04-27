package no.uib.inf101.quiz.view;

import java.awt.BorderLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.JFrame;

import no.uib.inf101.quiz.controller.QuizController;
import no.uib.inf101.quiz.controller.QuizInputController;
import no.uib.inf101.quiz.model.Quiz;

public class QuizGUI extends JFrame {
    public QuizGUI(Quiz quiz) {
        super("Quiz");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // 1) Opprett panel og controller
        QuizPanel quizPanel = new QuizPanel();
        QuizController controller = new QuizController(quiz, quizPanel);
        QuizInputController inputController = new QuizInputController(controller, quizPanel);

        // 2) Koble input til både panel og frame
        quizPanel.setFocusable(true);
        quizPanel.addKeyListener(inputController);
        addKeyListener(inputController);

        // 3) Legg til panelet
        add(quizPanel, BorderLayout.CENTER);
        setSize(800, 600);
        setResizable(false);
        setLocationRelativeTo(null);

        // 4) Be om fokus når vinduet åpnes
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowOpened(WindowEvent e) {
                quizPanel.requestFocusInWindow();
            }
        });

        // 5) Vis ramme og oppdater view
        setVisible(true);
        controller.updateView();
    }
}
