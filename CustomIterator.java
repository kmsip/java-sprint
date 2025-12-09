//optional task
package sprint;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

public class CustomIterator implements Iterator<Integer> {
    private List<Integer> numbers;
    private int index;

    public CustomIterator(List<Integer> numbers) {
        this.numbers = numbers;
        this.index = 0;
    }

    public boolean hasNext() {
        if (index < numbers.size()) {
            return true;
        }
        return false;
    }

    public Integer next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        return numbers.get(index++);
    }
}
