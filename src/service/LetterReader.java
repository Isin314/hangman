package service;

import java.util.Scanner;

public class LetterReader {
    private final Scanner scanner;

    public LetterReader(Scanner scanner) {
        this.scanner = scanner;
    }
    public LetterReader(){
        this(new Scanner(System.in));
    }
    public String read(){
        return getInput();
    }
    private  String getInput() {
        if (!scanner.hasNextLine()) {
            throw new IllegalStateException("ввод прерван");
        }
        return scanner.nextLine();
    }

}
