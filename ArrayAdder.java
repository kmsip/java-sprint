package sprint;

public class ArrayAdder {
    public static int[] concatArrays(int[] arr1, int[] arr2) {

        int length1 = arr1.length;
        int length2 = arr2.length;
        int[] newArray = new int[length1 + length2];

        for (int i = 0; i < length1; i++) { // läheb läbi 1. array ja kopeerib inputi uude arraysse
            newArray[i] = arr1[i];
        }
        for (int i = 0; i < length1; i++) { // läheb läbi 2. array ja kopeerib inputi uude arraysse
            newArray[length1 + i] = arr2[i];
        }

        return newArray;

    }
}
