package sprint;

import java.util.Arrays;

public class Transformer {

    public int[] transform(int[] input) {

        if (input == null) {
            return input;
        }

        // remove duplicates
        boolean indexExists = true;

        int length = input.length;

        int[] tempArray = new int[length];

        for (int i = 0, uniqueCount = 0; i < length; i++) { // kopeerib input array

            if (i == uniqueCount) {
                if (indexExists) {
                    tempArray[i] = tempArray[uniqueCount++];
                }
            }
            int[] duplicateArray = new int[uniqueCount];
        }

        return result;
    }
}
