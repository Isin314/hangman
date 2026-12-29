package dto;

import java.util.Set;

public record GameState(String word,
                        int mistake,
                        Set<Character> inputtedLetters,
                        boolean end,
                        boolean won){}
