package sprint;

import java.util.ArrayList;

public class ArrayModifier {
    public static ArrayList<Double> removeElementsBetween(ArrayList<Double> list, int index1, int index2) {

        index1 = Math.max(0, index1);// kontrollib, et suurused oleks õiged
        index1 = Math.min(index1, list.size());
        index2 = Math.max(0, index2);
        index2 = Math.min(index2, list.size());

        if (index1 > index2) {
            int temp = index1;// numbrite vahetus
            index1 = index2;
            index2 = temp;
        }

        if (index1 == index2) {
            return list;
        }

        int elementNum = index2 - index1;

        for (int i = 0; i < elementNum; i++) {
            list.remove(index1);
        }

        return list;
    }
}