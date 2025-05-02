package no.uib.inf101.quiz;

import no.uib.inf101.quiz.controller.StartController;

/**
 * Application entry point for the quiz program
 *
 * Initializes and displays the start screen
 */
public class Main {

  /**
   * Starts the quiz application by creating the StartController
   */
  public static void main(String[] args) {
    new StartController();
  }
}
