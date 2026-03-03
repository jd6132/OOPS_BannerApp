class CharacterPattern {

    private char character;
    private String[] pattern;   // 7-line pattern

    // Constructor
    public CharacterPattern(char character, String[] pattern) {
        this.character = character;
        this.pattern = pattern;
    }

    // Getter for pattern
    public String[] getPattern() {
        return pattern;
    }

    // Getter for character
    public char getCharacter() {
        return character;
    }
}

public class UC7 {

    public static void main(String[] args) {

        // Create 7-line patterns
        CharacterPattern O = new CharacterPattern('O', new String[]{
            "  ***  ",
            " *   * ",
            "*     *",
            "*     *",
            "*     *",
            " *   * ",
            "  ***  "
        });

        CharacterPattern P = new CharacterPattern('P', new String[]{
            "*****  ",
            "*    * ",
            "*    * ",
            "*****  ",
            "*      ",
            "*      ",
            "*      "
        });

        CharacterPattern S = new CharacterPattern('S', new String[]{
            " ***** ",
            "*      ",
            "*      ",
            " ****  ",
            "      *",
            "      *",
            " ***** "
        });

        // Store patterns for OOPS
        CharacterPattern[] word = {O, O, P, S};

        // Print banner line by line (7 lines)
        for (int i = 0; i < 7; i++) {
            for (CharacterPattern cp : word) {
                System.out.print(cp.getPattern()[i] + "  ");
            }
            System.out.println();
        }
    }
}