public class UC6 {

    // Method to build letter O
    public static String[] buildO() {
        return new String[]{
            " *** ",
            "*   *",
            "*   *",
            "*   *",
            " *** "
        };
    }

    // Method to build letter P
    public static String[] buildP() {
        return new String[]{
            "**** ",
            "*   *",
            "**** ",
            "*    ",
            "*    "
        };
    }

    // Method to build letter S
    public static String[] buildS() {
        return new String[]{
            " ****",
            "*    ",
            " *** ",
            "    *",
            "**** "
        };
    }

    public static void main(String[] args) {

        String[] O1 = buildO();
        String[] O2 = buildO();
        String[] P  = buildP();
        String[] S  = buildS();

        // Print banner line by line
        for (int i = 0; i < 5; i++) {
            System.out.println(O1[i] + "  " + O2[i] + "  " + P[i] + "  " + S[i]);
        }
    }
}