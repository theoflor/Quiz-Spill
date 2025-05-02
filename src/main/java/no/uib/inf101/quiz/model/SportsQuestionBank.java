package no.uib.inf101.quiz.model;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Provides a bank of sports quiz questions
 *
 * Questions cover various sports topics and can be returned
 * in full or as a random subset
 */

public class SportsQuestionBank implements QuestionBank {

  private final List<Question> sportsQuestions = Arrays.asList(

      // EASY 
      new Question("Hvem vant fotball-VM i 2018?",
                   new String[] { "Kroatia", "Frankrike", "Brasil", "Tyskland" },
                   1, Difficulty.EASY),
      new Question("Hvor mange spillere er det på et fotballag?",
                   new String[] { "11", "10", "12", "9" },
                   0, Difficulty.EASY),
      new Question("Hva heter den norske skihopperen med flest seire?",
                   new String[] { "Anders Bardal", "Maren Lundby",
                                  "Anders Jacobsen", "Bjørn Wirkola" },
                   3, Difficulty.EASY),
      new Question("Hvilken farge har ledertrøyen i Tour de France?",
                   new String[] { "Rosa", "Rød", "Gul", "Grønn" },
                   2, Difficulty.EASY),
      new Question("Hvilken idrett driver Casper Ruud med?",
                   new String[] { "Tennis", "Golf", "Langrenn", "Basket" },
                   0, Difficulty.EASY),
      new Question("Hva kalles det når man scorer tre mål i én kamp?",
                   new String[] { "Hat-trick", "Full score", "Tresteg", "Hattrick" },
                   0, Difficulty.EASY),
      new Question("Hvilket lag spiller sine hjemmekamper på Old Trafford?",
                   new String[] { "Manchester City", "Arsenal", "Liverpool",
                                  "Manchester United" },
                   3, Difficulty.EASY),
      new Question("Hva heter Norges landslagstrener i herrefotball (2025)?",
                   new String[] { "Ståle Solbakken", "Egil Olsen",
                                  "Kjetil Rekdal", "Lars Lagerbäck" },
                   0, Difficulty.EASY),
      new Question("I hvilken sport konkurrerer man i 100 meter sprint?",
                   new String[] { "Svømming", "Friidrett", "Sykling", "Rugby" },
                   1, Difficulty.EASY),
      new Question("I hvilken sport er Magnus Carlsen verdensmester?",
                   new String[] { "Sjakk", "Bordtennis", "Golf", "E-sport" },
                   0, Difficulty.EASY),

      // MEDIUM 
      new Question("Hvem vant Ballon d'Or i 2023?",
                   new String[] { "Haaland", "Messi", "Mbappé", "Modric" },
                   1, Difficulty.MEDIUM),
      new Question("Hvor mange runder kjøres i Formel 1-løp (ca)?",
                   new String[] { "50-70", "20-30", "80-100", "30-40" },
                   0, Difficulty.MEDIUM),
      new Question("Hva heter ishockeyligaen i USA?",
                   new String[] { "NHL", "NFL", "NBA", "MLB" },
                   0, Difficulty.MEDIUM),
      new Question("Hvilket lag vant Champions League i 2022?",
                   new String[] { "PSG", "Liverpool", "Man City",
                                  "Real Madrid" },
                   3, Difficulty.MEDIUM),
      new Question("Hvor mange poeng gir en touchdown i amerikansk fotball?",
                   new String[] { "2", "3", "7", "6" },
                   3, Difficulty.MEDIUM),
      new Question("Hvem er kjent for å ha vunnet 8 OL-gull i sprint?",
                   new String[] { "Usain Bolt", "Carl Lewis",
                                  "Mo Farah", "Michael Johnson" },
                   0, Difficulty.MEDIUM),
      new Question("Hva heter den norske håndballspilleren med kallenavnet «Bolla»?",
                   new String[] { "Camilla Herrem", "Nora Mørk",
                                  "Heidi Løke", "Kari Brattset" },
                   2, Difficulty.MEDIUM),
      new Question("Hvilket land arrangerte fotball-VM i 2022?",
                   new String[] { "Qatar", "Brasil", "Tyskland", "USA" },
                   0, Difficulty.MEDIUM),
      new Question("Hvilket land har vunnet flest OL-medaljer totalt?",
                   new String[] { "USA", "Sovjetunionen", "Kina", "Tyskland" },
                   0, Difficulty.MEDIUM),
      new Question("Hvem er hovedtrener for Vålerenga (2025)?",
                   new String[] { "Kjetil Rekdal", "Geir Bakke",
                                  "Petter Myhre", "Dag-Eilev Fagermoe" },
                   1, Difficulty.MEDIUM),

      // HARD 
      new Question("Hvem ble top scorer i LaLiga 2023/24 sesongen?",
                   new String[] { "Alexander Sørloth", "Robert Lewandowski",
                                  "Raphinha", "Artem Dovbyk" },
                   3, Difficulty.HARD),
      new Question("Hvor mange gull vant Norge i Vinter-OL 2022?",
                   new String[] { "13", "16", "10", "9" },
                   1, Difficulty.HARD),
      new Question("Hvilken klubb startet Erling Haaland sin karriere i?",
                   new String[] { "Bryne", "Molde", "RB Salzburg", "Vålerenga" },
                   0, Difficulty.HARD),
      new Question("Hva er verdensrekorden på 100 meter for menn?",
                   new String[] { "9.69", "9.63", "9.58", "9.72" },
                   2, Difficulty.HARD),
      new Question("Hvilket år ble FIFA grunnlagt?",
                   new String[] { "1904", "1920", "1896", "1912" },
                   0, Difficulty.HARD),
      new Question("Hvem har scoret flest mål i en enkelt VM-turnering?",
                   new String[] { "Just Fontaine", "Pelé", "Müller", "Ronaldo" },
                   0, Difficulty.HARD),
      new Question("Hvem vant Tour de France 2014?",
                   new String[] { "Chris Froome", "Alberto Contador",
                                  "Nairo Quintana", "Vicenzo Nibali" },
                   3, Difficulty.HARD),
      new Question("Hvor mange gule kort før utvisning i håndball?",
                   new String[] { "3", "2", "1", "0" },
                   0, Difficulty.HARD),
      new Question("Hva heter hovedtreneren til Brann (2025)?",
                   new String[] { "Freyr Alexandersson", "Eirik Horneland",
                                  "Erik Huseklepp", "Rikard Norling" },
                   0, Difficulty.HARD),
      new Question("Hva er høyden på en basketballkurv fra bakken?",
                   new String[] { "2.90 m", "3.05 m", "2.45 m", "3.50 m" },
                   1, Difficulty.HARD)
  );

  /**
   * Returns a random list of sports questions
   *
   * @param numberOfQuestions the maximum number of questions to return
   * @return a list of randomly selected questions, up to the specified size
   */
  @Override
  public List<Question> getRandomQuestions(int numberOfQuestions) {
    Collections.shuffle(sportsQuestions);
    return sportsQuestions.subList(
        0, Math.min(numberOfQuestions, sportsQuestions.size()));
  }

  /**
   * Returns all available sports questions in their default order
   *
   * @return the complete list of sports questions
   */
  @Override
  public List<Question> getAllQuestions() {
    return sportsQuestions;
  }
}
