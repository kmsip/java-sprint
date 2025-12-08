package sprint;

public class ArraySorter {
    public double[] sortArray(double[] arr) {

        double[] array = new double[arr.length];
        int length = arr.length;

        for (int i = 0; i < length; i++) { // läheb läbi array ja kopeerib inputi uude arraysse
            array[i] = arr[i];
        }

        for (int i = 0; i < length - 1; i++) { // bubble sort - loendab, mitu korda läbib
            for (int j = 0; j < length - i - 1; j++) { // võrdleb kõrvuti elemente
                if (array[j] > array[j + 1]) { // võrdleb praegust ja järgmist elementi

                    double temp = array[j]; // vahetab õigesse järjekorda
                    array[j] = array[j + 1];
                    array[j + 1] = temp;

                }

            }

        }

        return array;

    }

}
