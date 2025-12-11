package sprint;

public class Fibonacci {
    public int calculateFibonacci(int n) {
        if (n < 0) {
            return -1;
        }
        if (n == 1) {
            return 1;
        }
        if (n == 0) {
            return 0;
        }
        return calculateFibonacci(n - 1) + calculateFibonacci(n - 2);// number 1 koha võrra tagasi pluss 2 koha võrra
                                                                     // tagasi
    }

}
// index n = 6
// number indexis 6 = 8
// 0 1 1 2 3 5 8 13 21 34 55