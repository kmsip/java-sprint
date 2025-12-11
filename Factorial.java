package sprint;

public class Factorial {
    public int calculateFactorial(int n) {

        if (n > 1) {
            return n * calculateFactorial(n - 1); // recursive function - kutsub iseennast
        }
        if (n < 0) {
            return 0;
        } else {
            return 1;
        }
    }

}
