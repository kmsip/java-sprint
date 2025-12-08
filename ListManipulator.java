package sprint;

import java.util.List;
import java.util.ArrayList;

public class ListManipulator {
    public List<String> manipulateList(List<String> list) {

        List<String> newList = new ArrayList<String>();

        for (int i = 0; i < list.size(); i++) {

            newList.add(list.get(i));

        }
        if (!newList.isEmpty()) {
            newList.remove(newList.size() - 1);

            if (newList.isEmpty()) {
                newList.add("first");
                return newList;

            }
            newList.set(newList.size() - 1, "The size of the list is " + newList.size());
            newList.add("last");
            newList.set(0, "first");

        }

        return newList;

    }

}
