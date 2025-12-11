package sprint;

public class OccurrenceCounter {
    public int countOccurrences(int[] arr, int element, int index) {

        if (arr == null || arr.length == 0) { // null või tühi array
            return 0;
        }
        if (index < 0) { // negatiivne index
            return 0;
        }
        if (index >= arr.length) { // index jääb array pikkusest välja (out of bounds)
            return 0;
        }
        int count = (arr[index] == element) ? 1 : 0; // võrdleb praegust elementi indexi asukohas oleva elemendiga
        // teeb sama, mis järgnev:
        // if (arr[index] == element) {
        // count = 1;
        // } else {
        // count = 0;
        // }

        return count + countOccurrences(arr, element, index + 1);
    }

}
