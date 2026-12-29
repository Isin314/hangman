package view;

import dto.GameState;
import service.HangmanArt;

import java.util.Set;

public class ConsoleRenderer implements Renderer {
    public void beginRender(){
        System.out.println("Привет! [и]грать или [в]ыйти");
        System.out.println("Введите букву");
    }

    public void gameloopRender(GameState gameState){
        System.out.println(HangmanArt.findArtByMistake(gameState.mistake()).getArt());
        System.out.printf("использованные буквы: %s\n", gameState.inputtedLetters());
        printMaskedWord(gameState.word(), gameState.inputtedLetters());
        System.out.println("Введите букву");
    }

    private void printMaskedWord(String word, Set<Character> inputtedLetters) {
        for (char letter : word.toCharArray()) {
            if (inputtedLetters.contains(letter)) {
                System.out.print(letter);
            } else {
                System.out.print("*");
            }
        }
        System.out.print("\n");
    }
    public void endgameRender(GameState gameState){

        System.out.println(HangmanArt.findArtByMistake(gameState.mistake()).getArt());
        System.out.printf("использованные буквы: %s\n", gameState.inputtedLetters());
        printMaskedWord(gameState.word(), gameState.inputtedLetters());
        if(gameState.won()) {
            System.out.println("Вы победили!");
        }
        else{
            System.out.println("Вы Проиграли!");
        }
        System.out.printf("Слово было %s\n", gameState.word());
    }

    public void wrongInputRender() {
        System.out.println("Вы ввели неверную букву");
        System.out.println("Введите букву повторно");
    }

}
