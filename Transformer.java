package sprint;

public class Transformer {

    public static int[] transform(int[] input) {

        if (input == null) {
            return input;
        }

        int length = input.length;
        int uniqueCount = 0;

        int[] tempArray = new int[length];

        // remove duplicates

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

        // sort descending

        int[] descendingArray = new int[duplicateArray.length];

        for (int i = 0; i < duplicateArray.length; i++) { // läheb läbi array ja kopeerib inputi uude arraysse
            descendingArray[i] = duplicateArray[i];
        }

        for (int i = 0; i < duplicateArray.length - 1; i++) { // bubble sort - loendab, mitu korda läbib
            for (int j = 0; j < duplicateArray.length - i - 1; j++) { // võrdleb kõrvuti elemente
                if (descendingArray[j] < descendingArray[j + 1]) { // võrdleb praegust ja järgmist elementi

                    int temp = descendingArray[j]; // vahetab õigesse järjekorda
                    descendingArray[j] = descendingArray[j + 1];
                    descendingArray[j + 1] = temp;

                }

            }

        }
        // Replace every third element with the sum of the two preceding elements
        int[] replaceThird = new int[descendingArray.length];

        for (int i = 0; i < descendingArray.length; i++) {
            if (i >= 2 && (i + 1) % 3 == 0) {
                replaceThird[i] = descendingArray[i - 1] + descendingArray[i - 2];

            } else {
                replaceThird[i] = descendingArray[i];
            }

        }

        // return reversed array

        int[] result = new int[replaceThird.length];

        for (int i = 0; i < replaceThird.length; i++) {
            result[i] = replaceThird[replaceThird.length - 1 - i];

        }

        return result;
    }
}
