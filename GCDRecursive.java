package sprint;

public class GCDRecursive {
    public int gcd(int a, int b) {
        Math.abs(b);
        Math.abs(a);

        if (b == 0) {
            return a;
        }

        return gcd(b, a % b);

    }

}
// tavaline euclidean algorithm
// while (b != 0){
// int t = 0;
// t = b;
// b = a % b;
// a = t;
// }

// return a;
