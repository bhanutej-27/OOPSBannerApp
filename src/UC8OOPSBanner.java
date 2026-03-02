import java.util.HashMap;
import java.util.Map;
public class UC8OOPSBanner {
    public static Map<Character, String[]> buildCharacterPatterns() {

        Map<Character, String[]> patternMap = new HashMap<>();

      
        patternMap.put('O', new String[]{
                " ***** ",
                "*     *",
                "*     *",
                "*     *",
                "*     *",
                "*     *",
                " ***** "
        });

        patternMap.put('P', new String[]{
                " ***** ",
                "*     *",
                "*     *",
                " ***** ",
                "*      ",
                "*      ",
                "*      "
        });


        patternMap.put('S', new String[]{
                " ***** ",
                "*      ",
                "*      ",
                " ***** ",
                "      *",
                "      *",
                " ***** "
        });

        return patternMap;
    }

    /**
     * Renders the banner word using stored patterns.
     *
     * @param message Word to display
     * @param patternMap Map containing character patterns
     */
    public static void renderBanner(String message, Map<Character, String[]> patternMap) {

        // Loop through 7 rows
        for (int row = 0; row < 7; row++) {

            StringBuilder line = new StringBuilder();

            // Loop through each character
            for (char ch : message.toCharArray()) {

                String[] pattern = patternMap.get(ch);

                if (pattern != null) {
                    line.append(pattern[row]).append("  ");
                }
            }

            System.out.println(line);
        }
    }

    /**
     * Main Method
     */
    public static void main(String[] args) {

        // Step 1: Build pattern map
        Map<Character, String[]> patternMap = buildCharacterPatterns();

        // Step 2: Render OOPS banner
        renderBanner("OOPS", patternMap);
    }
}