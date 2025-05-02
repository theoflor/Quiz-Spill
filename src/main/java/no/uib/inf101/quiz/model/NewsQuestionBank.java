package no.uib.inf101.quiz.model;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * A question bank that provides news quiz questions
 *
 * Questions cover recent events and may be returned in full or
 * as a random subset
 */
public class NewsQuestionBank implements QuestionBank {

  private final List<Question> newsQuestions = Arrays.asList(
        
    // EASY
    new Question("Hva heter naværende statsminister i Norge?",
                 new String[] { "Erna Solberg", "Jens Stoltenberg", "Jonas Gahr Støre",
                                "Trine Skei Grande" },
                 2, Difficulty.EASY),
    new Question("Hvem ble kåret til årets Bergenser i 2024?",
                 new String[] { "Leo Ajkic", "Erna Solberg", "Kurt Nilsen", "Christian Rieber" },
                 3, Difficulty.EASY),
    new Question("Hvilket virus forårsaket en global pandemi i 2020?",
                 new String[] { "Ebola", "Zika", "SARS-CoV-2", "MERS" },
                 2, Difficulty.EASY),
    new Question("Hvilket land arrangerte sommer-OL i 2016?",
                 new String[] { "Brasil", "Japan", "Kina", "Storbritannia" },
                 0, Difficulty.EASY),
    new Question("Hvem ble USAs president i 2021?",
                 new String[] { "Donald Trump", "Barack Obama", "Joe Biden", "Kamala Harris" },
                 2, Difficulty.EASY),
    new Question("Hva heter den britiske avisa som ble kjent for 'Panama Papers'?",
                 new String[] { "The Guardian", "Financial Times", "The Times", "Daily Mail" },
                 0, Difficulty.EASY),
    new Question("Hvilken by holdt COP26-klimakonferansen i 2021?",
                 new String[] { "Paris", "Glasgow", "New York", "Tokyo" },
                 1, Difficulty.EASY),
    new Question("Hvilket selskap utviklet vaksinen Comirnaty mot COVID-19?",
                 new String[] { "Moderna", "Pfizer-BioNTech", "AstraZeneca",
                                "Johnson & Johnson" },
                 1, Difficulty.EASY),
    new Question("Hvilken sportssending har NRK ansvaret for i Norge?",
                 new String[] { "Fotball-VM", "Sommer-OL", "Tour de France", "FIS-VM" },
                 1, Difficulty.EASY),
    new Question("I hvilket hav ligger den filippinske øya Palawan?",
                 new String[] { "Atlanterhavet", "Indiahavet", "Stillehavet", "Nordishavet" },
                 2, Difficulty.EASY),
    new Question("Hvilket selskap eier nyhetskanalen CNN?",
                 new String[] { "Disney", "Comcast", "Warner Bros.", "ViacomCBS" },
                 1, Difficulty.EASY),
    new Question("Hvor mange medlemsland har FN?",
                 new String[] { "192", "195", "197", "200" },
                 1, Difficulty.EASY),

    // MEDIUM
    new Question("Hvilket land trakk seg fra Paris-avtalen i 2017?",
                 new String[] { "Australia", "USA", "Kina", "Russland" },
                 1, Difficulty.MEDIUM),
    new Question("Hva er navnet på EU-prosjektet for vaksinedistribusjon i 2021?",
                 new String[] { "VaccinEU", "COVAX", "VaxAll", "EU-Shield" },
                 1, Difficulty.MEDIUM),
    new Question("Hvilken tech-grunnlegger solgte Twitter i 2022?",
                 new String[] { "Jack Dorsey", "Elon Musk", "Jeff Bezos", "Mark Zuckerberg" },
                 1, Difficulty.MEDIUM),
    new Question("Hvilket land protesterte mot OL i Kina i 2022 pga menneskerettigheter?",
                 new String[] { "USA", "Russland", "Japan", "Australia" },
                 0, Difficulty.MEDIUM),
    new Question("Hva kalles Norges humanitære innsatsorganisasjon i utlandet?",
                 new String[] { "NORAD", "Røde Kors", "NRC", "Save the Children" },
                 0, Difficulty.MEDIUM),
    new Question("Hvilken avis publiserte 'Snowden-avsløringene' i 2013?",
                 new String[] { "The New York Times", "The Guardian", "Der Spiegel",
                                "Le Monde" },
                 1, Difficulty.MEDIUM),
    new Question("Hvem ble valgt til leder for WHO i 2017?",
                 new String[] { "Margaret Chan", "Tedros Adhanom Ghebreyesus",
                                "Gro Harlem Brundtland", "Mario Monti" },
                 1, Difficulty.MEDIUM),
    new Question("Hvilken avtale regulerer atomvåpen i Arktis?",
                 new String[] { "START-avtalen", "INF-avtalen", "SALT-avtalen",
                                "Østersjøavtalen" },
                 2, Difficulty.MEDIUM),
    new Question("Hvilket år startet den russiske invasjonen av Ukraina?",
                 new String[] { "2021", "2022", "2020", "2019" },
                 1, Difficulty.MEDIUM),
    new Question("Hva heter NATO-forsvarsministermøtet som ble holdt i Norge 2023?",
                 new String[] { "DefMin23", "OsloMøtet", "NATO54", "Atlanterhavsmøtet" },
                 3, Difficulty.MEDIUM),
    new Question("Hvor mye penger kom Nokas ranerne unna med?",
                 new String[] { "100", "57,2", "25,6", "30.5" },
                 1, Difficulty.MEDIUM),

    // HARD
    new Question("Hvilket økonomisk prinsipp lå bak 'Quantitative Easing' etter 2008-krisen?",
                 new String[] { "Monetarisme", "Keynesianisme", "Austrittsteori",
                                "Supply-side" },
                 1, Difficulty.HARD),
    new Question("Hva er navnet på FNs resolusjon som omhandler kvinner i konflikt?",
                 new String[] { "1325", "2158", "2422", "2678" },
                 0, Difficulty.HARD),
    new Question("Hvilket år ble Doha-runden i WTO lansert?",
                 new String[] { "1995", "2001", "2007", "2013" },
                 2, Difficulty.HARD),
    new Question("Hvilken artikkel i EUs charter om grunnleggende rettigheter omhandler asylrett?",
                 new String[] { "Artikkel 1", "Artikkel 18", "Artikkel 19", "Artikkel 38" },
                 3, Difficulty.HARD),
    new Question("Hva het forhandlingene som førte til Paris-avtalen i 2015?",
                 new String[] { "COP21", "Kyoto Protocol", "Copenhagen Summit", "Rio+20" },
                 0, Difficulty.HARD),
    new Question("Hvem var USAs utenriksminister under Cuba-krisen i 1962?",
                 new String[] { "Dean Rusk", "John Foster Dulles", "Henry Kissinger",
                                "William P. Rogers" },
                 0, Difficulty.HARD),
    new Question("Hvilket land ledet G20-møtet i 2017?",
                 new String[] { "Brasil", "Tyskland", "Japan", "Kina" },
                 3, Difficulty.HARD),
    new Question("Hva er navnet på Kinas digitale valuta lansert 2020?",
                 new String[] { "eYuan", "DCEP", "eRMB", "Digital Yuan" },
                 1, Difficulty.HARD),
    new Question("Hvilken domstol fastslo at Brexit krever parlamentets godkjenning i 2017?",
                 new String[] { "Høyesterett (UK)", "EKMR", "EU-domstolen",
                                "Supreme Court (US)" },
                 0, Difficulty.HARD),
    new Question("Under hvilket toppmøte ble Paris-avtalen signert i 2016?",
                 new String[] { "COP22", "COP23", "COP21", "COP20" },
                 2, Difficulty.HARD)
  );

  /**
   * Returns a random list of questions from the news bank
   *
   * @param numberOfQuestions the maximum number of questions to return
   * @return a list of randomly selected questions, up to the specified size
   */
  @Override
  public List<Question> getRandomQuestions(int numberOfQuestions) {
    Collections.shuffle(newsQuestions);
    return newsQuestions.subList(
        0, Math.min(numberOfQuestions, newsQuestions.size()));
  }

  /**
   * Returns all available news questions in their default order
   *
   * @return the complete list of news questions
   */
  @Override
  public List<Question> getAllQuestions() {
    return newsQuestions;
  }
  
}
