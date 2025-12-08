package sprint;

import java.util.ArrayList;
import java.util.Arrays;

public class ArrayFilter {
    public static int[][] filterBySum(int[][] intArray, int int1) {

        ArrayList<int[]> filtered = new ArrayList<>();

        for (int i = 0; i < intArray.length; i++) {
            int[] row = intArray[i];
            int sum = 0;

            for (int j = 0; j < row.length; j++) {
                sum += row[j];
            }
            if (sum >= int1) {
                filtered.add(row);
            }
        }

        int[][] result = new int[filtered.size()][];
        for (int i = 0; i < filtered.size(); i++) {
            result[i] = filtered.get(i);
        }

        return result;

    }
}