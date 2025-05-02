package no.uib.inf101.quiz.model;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * A question bank that provides history themed quiz questions
 *
 * Questions are stored in a fixed list and can be returned in full or
 * as a random subset
 */

public class HistoryQuestionBank implements QuestionBank {

  private final List<Question> historyQuestions = Arrays.asList(

        // EASY
      new Question("Når startet andre verdenskrig?",
                   new String[] { "1914", "1918", "1939", "1945" },
                   2, Difficulty.EASY),
      new Question("Hvilket år startet første verdenskrig?",
                   new String[] { "1912", "1914", "1916", "1918" },
                   1, Difficulty.EASY),
      new Question("I hvilket århundre fant den amerikanske uavhengighetskrigen sted?",
                   new String[] { "1600-tallet", "1700-tallet", "1800-tallet", "1900-tallet" },
                   1, Difficulty.EASY),
      new Question("Hvem var statsminister i Storbritannia under andre verdenskrig?",
                   new String[] { "Winston Churchill", "Neville Chamberlain", "Clement Attlee", "Anthony Eden" },
                   0, Difficulty.EASY),
      new Question("Hva het den romerske keiseren da Jerusalem falt i år 70 e.Kr.?",
                   new String[] { "Nero", "Augustus", "Tiberius", "Caligula" },
                   0, Difficulty.EASY),
      new Question("Hvilket år ble Berlinmuren bygget?",
                   new String[] { "1959", "1961", "1963", "1965" },
                   1, Difficulty.EASY),
      new Question("Hvem grunnla det mongolske imperiet?",
                   new String[] { "Attila", "Genghis Khan", "Kublai Khan", "Tamerlane" },
                   1, Difficulty.EASY),
      new Question("Hva heter pesten som herjet i Europa på 1300-tallet?",
                   new String[] { "Svartedauden", "Spanskesyken", "Justinian-pesten", "Koperpesten" },
                   0, Difficulty.EASY),
      new Question("I hvilket århundre fant den industrielle revolusjon sted i Storbritannia?",
                   new String[] { "1500-tallet", "1600-tallet", "1700-tallet", "1800-tallet" },
                   3, Difficulty.EASY),
      new Question("Hvilken sivilisasjon brukte hieroglyfer?",
                   new String[] { "Aztekerne", "Gresk", "Egyptiske", "Romerriket" },
                   2, Difficulty.EASY),

      // MEDIUM
      new Question("Hvem var dronning av England under den viktorianske epoken?",
                   new String[] { "Elizabeth I", "Victoria", "Anne", "Elizabeth II" },
                   1, Difficulty.MEDIUM),
      new Question("Hvilken by var hovedstad i Inkariket?",
                   new String[] { "Cuzco", "Tenochtitlan", "Machu Picchu", "Teotihuacan" },
                   0, Difficulty.MEDIUM),
      new Question("Hva var navnet på middelalderens handelsallianse rundt Østersjøen?",
                   new String[] { "Hanseforbundet", "Silkeveien", "Vandretogene", "Schengen" },
                   0, Difficulty.MEDIUM),
      new Question("Hvem oppdaget penicillin i 1928?",
                   new String[] { "Alexander Fleming", "Louis Pasteur", "Robert Koch", "Marie Curie" },
                   0, Difficulty.MEDIUM),
      new Question("Hvilket land var vert for den første olympiaden i moderne tid (1896)?",
                   new String[] { "USA", "Gresk", "Frankrike", "Storbritannia" },
                   1, Difficulty.MEDIUM),
      new Question("Hvilket år falt Romerrikets vestlige del?",
                   new String[] { "395", "410", "476", "500" },
                   2, Difficulty.MEDIUM),
      new Question("Hva het egypteren som ble farao som 9-åring ca. 1332 f.Kr.?",
                   new String[] { "Tutankhamun", "Ramses II", "Akhenaten", "Thutmosis III" },
                   0, Difficulty.MEDIUM),
      new Question("Hvilken epidemipest herjet i London i 1665?",
                   new String[] { "Svartedauden", "Den store pesten", "Spanskesyken", "Gul feber" },
                   1, Difficulty.MEDIUM),
      new Question("Hvem ledet den franske revolusjonen fra 1799?",
                   new String[] { "Robespierre", "Louis XVI", "Napoleon Bonaparte", "Danton" },
                   2, Difficulty.MEDIUM),
      new Question("Når ble Magna Carta undertegnet?",
                   new String[] { "1215", "1250", "1307", "1348" },
                   0, Difficulty.MEDIUM),

      // HARD
      new Question("Hvilket år startet den trettiårskrigen i Europa?",
                   new String[] { "1618", "1625", "1632", "1648" },
                   0, Difficulty.HARD),
      new Question("Hvem var den siste fellaongolen i Sverige før den politiske reformen 1809?",
                   new String[] { "Gustav III", "Karl XII", "Oscar I", "Christina" },
                   1, Difficulty.HARD),
      new Question("Hvilken slagmark ble Alexander den stores hær beseiret i 324 f.Kr.?",
                   new String[] { "Gaugamela", "Issos", "Hydaspes", "Arbela" },
                   2, Difficulty.HARD),
      new Question("Hvilket dynasti bygde Det forbudte by i Kina?",
                   new String[] { "Ming", "Qing", "Tang", "Song" },
                   0, Difficulty.HARD),
      new Question("Hva var navnet på krigen mellom Sparta og Athen i 431 f.Kr.?",
                   new String[] { "Peloponneskrigen", "Perserkrigen", "Ikaria-opprøret", "Korintkrigen" },
                   0, Difficulty.HARD),
      new Question("Hvilket år begynte den industrielle revolusjon i USA?",
                   new String[] { "1780", "1800", "1820", "1850" },
                   1, Difficulty.HARD),
      new Question("Hvem var storhertug av Moskva før Det russiske imperiet ble grunnlagt?",
                   new String[] { "Ivan III", "Ivan IV", "Peter den store", "Alexander I" },
                   0, Difficulty.HARD),
      new Question("Hva var navnet på den romerske erobreren som ødela Kartago i 149 f.Kr.?",
                   new String[] { "Scipio Africanus", "Julius Cæsar", "Marcus Aurelius", "Augustus" },
                   0, Difficulty.HARD),
      new Question("Under hvilket århundre foregikk Tang-dynastiets gullalder i Kina?",
                   new String[] { "600-700", "700-800", "800-900", "900-1000" },
                   1, Difficulty.HARD),
      new Question("Hva var navnet på den første storflodbølgen i Mesopotamia ifølge Gilgamesh-eposet?",
                   new String[] { "Utnapisjtin flommen", "Deluge", "Noahs flod", "Eridu-katastrofen" },
                   0, Difficulty.HARD)
  );

  /**
   * Returns a random list of questions from the history bank
   *
   * @param numberOfQuestions the maximum number of questions to return
   * @return a list of randomly selected questions, up to the specified size
   */
  @Override
  public List<Question> getRandomQuestions(int numberOfQuestions) {
    Collections.shuffle(historyQuestions);
    return historyQuestions.subList(0,
        Math.min(numberOfQuestions, historyQuestions.size()));
  }

  /**
   * Returns all available history questions in their default order
   *
   * @return the complete list of history questions
   */
  @Override
  public List<Question> getAllQuestions() {
    return historyQuestions;
  }
}
