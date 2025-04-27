package no.uib.inf101.quiz.model;

import java.util.Collections;

public class RandomMode implements GameMode {

	@Override
	public String getDisplayName() {
		return "Random Mode";
	}

	@Override
	public void init(Quiz quiz) {
		Collections.shuffle(quiz.getAllQuestions());
	}

	@Override
	public boolean isOver(Quiz quiz) {
		return quiz.isGameOver();
	}

	@Override
	public void prepareNext(Quiz quiz) {
	}
}
