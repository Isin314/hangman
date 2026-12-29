package service;

public enum HangmanArt {
    STAGE_0("""
        +---+
        |  |
        |
        |
        |
        |
        ========="""),
    STAGE_1("""
        +---+
        |  |
        |  O
        |
        |
        |
        ========="""),
    STAGE_2("""
        +---+
        |  |
        |  O
        |  |
        |
        |
        ========="""),
    STAGE_3("""
        +---+
        |  |
        |  O
        | /|
        |
        |
        ========="""),
    STAGE_4("""
        +---+
        |  |
        |  O
        | /|\\
        |
        |
        ========="""),
    STAGE_5("""
        +---+
        |  |
        |  O
        | /|\\
        | /
        |
        ========="""),
    STAGE_6("""
        +---+
        |  |
        |  O
        | /|\\
        | / \\
        |
        =========""");

    private final String art;
    private static final HangmanArt[] VALUES = values();

    HangmanArt(String art){
        this.art = art;
    }

    public String getArt() {
        return art;
    }
    public static HangmanArt findArtByMistake(int mistake){
        if (mistake < 0 || mistake >= VALUES.length){
            throw new IllegalArgumentException("количество ошибок для получения изображения висельника от 0 до" + (values().length-1));
        }
        return VALUES[mistake];
    }
}
