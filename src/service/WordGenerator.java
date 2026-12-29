package service;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Stream;

public class WordGenerator {
    List<String> words;
    public WordGenerator(String fileName){
        this.words = loadWords(fileName);
        if (words.isEmpty()) {
            String message = String.format("Список слов пуст. файл %s", fileName);
            throw new IllegalStateException(message);
        }
    }
    public String generate(){
        int randomIndex = ThreadLocalRandom.current().nextInt(words.size());
        return words.get(randomIndex);
    }
    private List<String> loadWords(String fileName) {
        String wordRegex = "[а-яё]+";
        Path path = Paths.get(fileName);
        try (Stream<String> words = Files.lines(path)) {
            return words.map(word -> word.toLowerCase(Locale.ROOT))
                    .filter(word -> word.matches(wordRegex))
                    .toList();
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
