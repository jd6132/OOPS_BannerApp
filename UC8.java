class BannerCharacterArray {
    private String[] pattern;

    public BannerCharacterArray(String[] pattern) {
        this.pattern = pattern;
    }

    public String[] getPattern() {
        return pattern;
    }
}

public class BannerMapDemo {

    // Function to render the banner word
    public static void renderBanner(String word, Map<Character, BannerCharacterArray> map) {
        int rows = map.get(word.charAt(0)).getPattern().length;

        for (int i = 0; i < rows; i++) {
            for (char c : word.toCharArray()) {
                BannerCharacterArray b = map.get(c);
                System.out.print(b.getPattern()[i] + "  ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        Map<Character, BannerCharacterArray> bannerMap = new HashMap<>();

        // Pattern for O
        bannerMap.put('O', new BannerCharacterArray(new String[]{
                " *** ",
                "*   *",
                "*   *",
                "*   *",
                " *** "
        }));

        // Pattern for P
        bannerMap.put('P', new BannerCharacterArray(new String[]{
                "**** ",
                "*   *",
                "**** ",
                "*    ",
                "*    "
        }));

        // Pattern for S
        bannerMap.put('S', new BannerCharacterArray(new String[]{
                " ****",
                "*    ",
                " *** ",
                "    *",
                "**** "
        }));

        // Word to print
        String word = "OOPS";

        renderBanner(word, bannerMap);
    }
}