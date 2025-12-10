package sprint;

import java.util.Arrays;

public class AnagramChecker {
    public static String areAnagrams(String input1, String input2) {
        String clean1 = input1.toLowerCase().replaceAll("[^a-z0-9]", "");
        String clean2 = input2.toLowerCase().replaceAll("[^a-z0-9]", "");

        char tempArray1[] = clean1.toCharArray();
        char tempArray2[] = clean2.toCharArray();

        Arrays.sort(tempArray1);
        Arrays.sort(tempArray2);

        String sorted1 = new String(tempArray1);
        String sorted2 = new String(tempArray2);

        if (sorted1.equals(sorted2)) {
            return "true";
        } else {
            return "false";
        }

    }
}
