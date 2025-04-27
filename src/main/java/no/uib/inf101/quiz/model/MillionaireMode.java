package no.uib.inf101.quiz.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MillionaireMode implements GameMode {
        @Override
        public void init(Quiz quiz) {
            // Hent alle
            List<Question> all = new ArrayList<>(quiz.getAllQuestions());
            // Del i 3 grupper
            List<Question> easy   = new ArrayList<>(), 
                           medium = new ArrayList<>(), 
                           hard   = new ArrayList<>();
            for (Question q : all) {
                switch (q.getDifficulty()) {
                    case EASY   -> easy.add(q);
                    case MEDIUM -> medium.add(q);
                    case HARD   -> hard.add(q);
                }
            }
            // Stokk hver gruppe
            Collections.shuffle(easy);
            Collections.shuffle(medium);
            Collections.shuffle(hard);
    
            // Plukk ut 3–4–3
            List<Question> ordered = new ArrayList<>();
            ordered.addAll(easy.subList(0, Math.min(3, easy.size())));
            ordered.addAll(medium.subList(0, Math.min(4, medium.size())));
            ordered.addAll(hard.subList(0, Math.min(3, hard.size())));
    
            // Sett nye spørsmål
            quiz.setQuestions(ordered);
        }
    
        @Override
        public void prepareNext(Quiz quiz) { /* ingen ting */ }
    
        @Override
        public boolean isOver(Quiz quiz) {
            return quiz.isGameOver();
        }
    
        @Override
        public String getDisplayName() {
            return "Millionær";
        }
    }