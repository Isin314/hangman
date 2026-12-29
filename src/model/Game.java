package model;

import dto.GameState;
import java.util.LinkedHashSet;
import java.util.Set;

public class Game {
    private static final int MISTAKE_AMOUNT = 6;
    private Set<Character> inputtedLetters;
    private String word;
    private int mistake;


    public void resetGame(String word){
        mistake = 0;
        this.word = word;
        if (inputtedLetters == null){
            inputtedLetters = new LinkedHashSet<>();
        }
        else{
            inputtedLetters.clear();
        }
    }

    public void makeStep(char letter){
        if (!inputtedLetters.contains(letter) && word.indexOf(letter) < 0) {
            mistake++;
        }
        inputtedLetters.add(letter);
    }
    private  boolean isEnd() {
        return isWon() || isLost();
    }
    private  boolean isWon() {
        for (char letter : word.toCharArray()) {
            if (!inputtedLetters.contains(letter)) {
                return false;
            }
        }
        return true;
    }
    private  boolean isLost() {
        return mistake >= MISTAKE_AMOUNT;
    }
    public GameState getState(){
        return  new GameState(word,
                mistake,
                new LinkedHashSet<>(inputtedLetters),
                isEnd(),
                isWon());
    }
}
