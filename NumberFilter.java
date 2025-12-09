//optional task
package sprint;

import java.util.List;
import java.util.ArrayList;
import java.util.Random;

public class NumberFilter {
    private List<Integer> numbers;

    public NumberFilter(int count, long seed) {
        this.numbers = generateRandomNumbers(count, seed);

    }

    private List<Integer> generateRandomNumbers(int count, long seed) {
        List<Integer> result = new ArrayList<>();
        Random r = new Random(seed);
        for (int i = 0; i < count; i++) {
            int randomNumber = r.nextInt(2001) - 1000;
            result.add(randomNumber);
        }
        return result;
    }

    public List<Integer> getAllPrimeNumbers() {
        List<Integer> result = new ArrayList<>();
        for (int n : numbers) {
            if (isPrime(n)) {
                result.add(n);
            }
        }
        return result;
    }

    private boolean isPrime(int n) {
        if (n <= 1)
            return false;
        if (n == 2)
            return true;
        if (n % 2 == 0)
            return false;

        int limit = (int) Math.sqrt(n);
        for (int i = 3; i <= limit; i += 2) {
            if (n % i == 0)
                return false;
        }
        return true;
    }

    public List<Integer> getDivisibleBy3ButNot5() {
        List<Integer> result = new ArrayList<>();
        for (int n : numbers) {
            if (n % 3 == 0 && n % 5 != 0) {
                result.add(n);
            }
        }
        return result;
    }

    public List<Integer> getSortedRemainingNumbers() {
        List<Integer> result = new ArrayList<>();
        for (int n : numbers) {
            if (n % 3 != 0 && n % 5 != 0) {
                result.add(n);
            }
        }
        result.sort((a, b) -> b - a);
        return result;
    }

    public double computeAverageOfRemainingNumbers() {
        List<Integer> remaining = getSortedRemainingNumbers();
        if (remaining.isEmpty()) {
            return 0.0;
        }
        double sum = 0;
        for (int n : remaining) {
            sum += n;
        }
        return sum / remaining.size();
    }

}
