package no.uib.inf101.quiz.model;

import java.util.Collections;
import java.util.List;

public class SportsQuestionBank implements QuestionBank {
    
    private final List<Question> sportsQuestions = List.of(
        
        new Question("Hvem vant fotball-VM i 2018?", new String[]{"Frankrike", "Kroatia", "Brasil", "Tyskland"}, 0, Difficulty.EASY),
        new Question("Hvor mange spillere er det på et fotballag?", new String[]{"11", "10", "12", "9"}, 0, Difficulty.EASY),
        new Question("Hva heter den norske skihopperen med flest seire?", new String[]{"Anders Bardal", "Maren Lundby", "Anders Jacobsen", "Bjørn Wirkola"}, 3, Difficulty.EASY),
        new Question("Hvilken farge har ledertrøyen i Tour de France?", new String[]{"Gul", "Rød", "Blå", "Grønn"}, 0, Difficulty.EASY),
        new Question("Hvilken idrett driver Casper Ruud med?", new String[]{"Tennis", "Golf", "Langrenn", "Basket"}, 0, Difficulty.EASY),
        new Question("Hva kalles det når man får tre mål i én kamp?", new String[]{"Hat-trick", "Full score", "Tresteg", "Hattrick"}, 0, Difficulty.EASY),
        new Question("Hvilket lag spiller på Old Trafford?", new String[]{"Manchester United", "Arsenal", "Liverpool", "Chelsea"}, 0, Difficulty.EASY),
        new Question("Hva heter Norges landslagstrener i herrefotball (2024)?", new String[]{"Ståle Solbakken", "Egil Olsen", "Kjetil Rekdal", "Lars Lagerbäck"}, 0, Difficulty.EASY),
        new Question("I hvilken sport konkurrerer man i 100 meter sprint?", new String[]{"Friidrett", "Svømming", "Sykling", "Rugby"}, 0, Difficulty.EASY),
        new Question("Hva slags ball brukes i basketball?", new String[]{"Oransje", "Grønn", "Gul", "Rød"}, 0, Difficulty.EASY),

        
        new Question("Hvem vant Ballon d'Or i 2023?", new String[]{"Messi", "Haaland", "Mbappé", "Modric"}, 0, Difficulty.MEDIUM),
        new Question("Hvor mange runder kjøres i Formel 1-løp (ca)?", new String[]{"50-70", "20-30", "80-100", "30-40"}, 0, Difficulty.MEDIUM),
        new Question("Hva heter ishockeyligaen i USA?", new String[]{"NHL", "NFL", "NBA", "MLB"}, 0, Difficulty.MEDIUM),
        new Question("Hvilket lag vant Champions League i 2022?", new String[]{"Real Madrid", "Liverpool", "Man City", "PSG"}, 0, Difficulty.MEDIUM),
        new Question("Hvor mange poeng gir en touchdown i amerikansk fotball?", new String[]{"6", "3", "7", "2"}, 0, Difficulty.MEDIUM),
        new Question("Hvem er kjent for å ha vunnet 8 OL-gull i sprint?", new String[]{"Usain Bolt", "Carl Lewis", "Mo Farah", "Michael Johnson"}, 0, Difficulty.MEDIUM),
        new Question("Hva heter den norske håndballspilleren med kallenavnet «Bolla»?", new String[]{"Heidi Løke", "Nora Mørk", "Camilla Herrem", "Kari Brattset"}, 0, Difficulty.MEDIUM),
        new Question("Hvilket land arrangerte fotball-VM i 2022?", new String[]{"Qatar", "Brasil", "Tyskland", "USA"}, 0, Difficulty.MEDIUM),
        new Question("Hvilket land har vunnet flest OL-medaljer totalt?", new String[]{"USA", "Sovjetunionen", "Kina", "Tyskland"}, 0, Difficulty.MEDIUM),
        new Question("I hvilken sport er Magnus Carlsen verdensmester?", new String[]{"Sjakk", "Bordtennis", "Golf", "E-sport"}, 0, Difficulty.MEDIUM),

        
        new Question("Hva heter dommeren i fotball som står ved sidelinjen?", new String[]{"Assistentdommer", "Linjevokter", "Kampleder", "Sidevakt"}, 0, Difficulty.HARD),
        new Question("Hvor mange gull vant Norge i Vinter-OL 2022?", new String[]{"16", "13", "10", "9"}, 0, Difficulty.HARD),
        new Question("Hvilken klubb spiller Erling Haaland for (2024)?", new String[]{"Manchester City", "Barcelona", "Real Madrid", "Bayern"}, 0, Difficulty.HARD),
        new Question("Hva er verdensrekorden på 100 meter for menn?", new String[]{"9.58", "9.63", "9.69", "9.72"}, 0, Difficulty.HARD),
        new Question("Hvilket år ble FIFA grunnlagt?", new String[]{"1904", "1920", "1896", "1912"}, 0, Difficulty.HARD),
        new Question("Hvem har scoret flest mål i en enkelt VM-turnering?", new String[]{"Just Fontaine", "Pelé", "Müller", "Ronaldo"}, 0, Difficulty.HARD),
        new Question("Hva heter det når man slår ballen ut av banen i baseball?", new String[]{"Home run", "Fly ball", "Pitch out", "Line drive"}, 0, Difficulty.HARD),
        new Question("Hvor mange gule kort før utvisning i håndball?", new String[]{"3", "2", "1", "0"}, 0, Difficulty.HARD),
        new Question("Hvor mange hull har en profesjonell golfbane?", new String[]{"18", "9", "12", "24"}, 0, Difficulty.HARD),
        new Question("Hva er høyden på en basketballkurv fra bakken?", new String[]{"3.05 m", "2.90 m", "2.45 m", "3.50 m"}, 0, Difficulty.HARD)
    );

    @Override
    public List<Question> getRandomQuestions(int numberOfQuestions) {
        Collections.shuffle(sportsQuestions);
        return sportsQuestions.subList(0, Math.min(numberOfQuestions, sportsQuestions.size()));
    }

    @Override
    public List<Question> getAllQuestions() {
        return sportsQuestions;
    }
}
