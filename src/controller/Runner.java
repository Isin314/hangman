package controller;

import dto.GameState;
import model.Game;
import service.LetterReader;
import service.WordGenerator;
import view.ConsoleRenderer;

public class Runner {
    public static final String PLAY_BUTTON = "и";
    public static final String EXIT_BUTTON = "в";
    public static final String LETTER_REGEX = "[а-яё]";
    Game game;
    WordGenerator wordGenerator;
    ConsoleRenderer consoleRenderer;
    LetterReader letterReader;

    public Runner(Game game, ConsoleRenderer consoleRenderer, WordGenerator wordGenerator, LetterReader letterReader) {
        this.game = game;
        this.consoleRenderer = consoleRenderer;
        this.wordGenerator = wordGenerator;
        this.letterReader = letterReader;
    }

    public void run(){
        while(true){
            gameBegin();
            gameCycle();
        }
    }
    private void gameBegin(){
        consoleRenderer.beginRender();
        String  choice = inputChoice();

        switch (choice) {
            case PLAY_BUTTON:
                break;
            case EXIT_BUTTON:
                System.exit(0);
        }
    }
    private String inputChoice(){
        String input;
        while (true){
            input = letterReader.read();
            if(input.length() == 1 && isValidMenuChoice(input)){
                break;
            }
            consoleRenderer.wrongInputRender();
        }
        return  input;
    }

    private boolean isValidMenuChoice(String choice) {
        return choice.equals(PLAY_BUTTON) || choice.equals(EXIT_BUTTON);
    }

    private void gameCycle(){
        String word = wordGenerator.generate();
        char letter;
        game.resetGame(word);
        GameState gameState;
        while (true){
            gameState = game.getState();
            if(gameState.end()){
                break;
            }
            consoleRenderer.gameloopRender(gameState);
            letter = inputLetter();
            game.makeStep(letter);
        }
        consoleRenderer.endgameRender(gameState);
    }
    private char inputLetter(){
        String input;
        while (true){
            input = letterReader.read();
            if(input.length() == 1 && input.matches(LETTER_REGEX)){
                break;
            }
                consoleRenderer.wrongInputRender();
        }
        return input.charAt(0);
    }
}
