package sprint;

public class Factorial {
    public int calculateFactorial(int n) { // factorial - korrutad kõik n-st väiksemad numbrid omavahel kokku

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
