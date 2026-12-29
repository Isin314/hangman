import controller.Runner;
import model.Game;
import service.LetterReader;
import service.WordGenerator;
import view.ConsoleRenderer;

import java.io.UncheckedIOException;

public  class Main {
    public static void main(String[] args){
        try {
            WordGenerator wordGenerator = new WordGenerator("src/resources/words.txt");
            ConsoleRenderer consoleRenderer = new ConsoleRenderer();
            LetterReader letterReader = new LetterReader();
            Game game = new Game();
            Runner runner = new Runner(game,consoleRenderer,wordGenerator,letterReader);
            runner.run();
        } catch (UncheckedIOException e) {
            System.err.printf("не удалось прочитать файл со словами: %s", e.getCause().getMessage());
            System.exit(1);
        } catch (IllegalStateException e) {
            System.err.printf("игра была прервана: %s", e.getMessage());
            System.exit(1);
        }

    }
}
