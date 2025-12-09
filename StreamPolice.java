package sprint;

import java.util.List;

public class StreamPolice {
    public List<Integer> processNumbers(List<Integer> numbers) {

        List<Integer> result = numbers.stream()
                .filter(num -> num > 0)
                .filter(num -> num % 10 == 0 || num % 5 != 0)
                .toList();

        return result;

    }

}
