package sprint;

public class ArrayInitializer {

    public int[] fillArray(int max) {

        int[] array = new int[max];

        if (max > 0) {

            array[0] = 1;

            for (int i = array[0]; i < max; i++) {
                array[i] = i + 1;
            }

            return array;

        } else {
            return new int[0];
        }
        if (max < 0) {
            return new int[0];
        }

    }

}
