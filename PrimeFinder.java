package sprint;

import java.util.ArrayList;
import java.util.List;

public class PrimeFinder {
    public static List<Integer> findPrimesUpTo(int limit) {
        List<Integer> primes = new ArrayList<>();

        for (int n = 2; n <= limit; n++) { // 0 ja 1 ei ole prime, alustad 2ga
            if (isPrime(n)) {
                primes.add(n);
            }
        }
        return primes;

    }

    private static boolean isPrime(int n) { // see oli kõik NumberFilteris juba tehtud korra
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

}
