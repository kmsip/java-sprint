package sprint;

import java.util.Arrays;

public class Transformer {

    public int[] transform(int[] input) {

        if (input == null) {
            return input;
        }

        // remove duplicates

        int length = input.length;
        int uniqueCount = 0;

        int[] tempArray = new int[length];

        for (int i = 0; i < length; i++) { // kopeerib input array

            boolean indexExists = false;

            for (int j = 0; j < uniqueCount; j++) {
                if (tempArray[j] == input[i]) {
                    indexExists = true;
                    break;
                }
            }

            if (!indexExists) {
                tempArray[uniqueCount] = input[i];
                uniqueCount++;
            }
        }
        int[] duplicateArray = new int[uniqueCount];
        for (int i = 0; i < uniqueCount; i++) {
            duplicateArray[i] = tempArray[i];

        }
        return duplicateArray;
    }
}
