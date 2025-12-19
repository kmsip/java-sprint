package sprint;

import java.util.ArrayList;

public class Transformer {

    public ArrayList<Integer> transform(ArrayList<Integer> input) {

        int length = input.size();

        ArrayList<Integer> tranformedInput = new ArrayList<Integer>();

        for (int i = 0; i < length; i++) {
            if (tranformedInput.get(i) == tranformedInput.get(i + 1)
                    || tranformedInput.get(i) == tranformedInput.get(i - 1)) {
                tranformedInput.remove(i);
            }
        }

        return tranformedInput;
    }

}
