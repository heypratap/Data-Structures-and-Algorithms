/**
 * Problem 13 - Print all positive divisors of n, where 1 <= n <= 1,000,000.
 * All methods use O(1) auxiliary space. The third method prints pairs
 * for comparison. Use printDivisorsSorted for ascending output in O(sqrt(n)).
 */

public class PrintDivisors {
    // O(n) time. Test every candidate.
    public static void printDivisorsBruteForce(int n) {

        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                System.out.print(i + " ");
            }
        }

    }

    // O(n) time. Every proper divisor is at most n / 2.
    public static void printDivisorsOptimized(int n) {

        for (int i = 1; i <= n / 2; i++) {
            if (n % i == 0) {
                System.out.print(i + " ");
            }
        }
        System.out.print(n);

    }

    // O(sqrt(n)) time. Print each factor pair together, in discovery order.
    public static void printDivisorsSqrt(int n) {

        for (int i = 1; (long) i * i <= n; i++) {
            if (n % i == 0) {
                int pairedDivisor = n / i;
                System.out.print(i + " ");
                if (i != pairedDivisor) {
                    System.out.print(pairedDivisor + " ");
                }
            }
        }
    }

    // O(sqrt(n)) time. Both passes print their divisors in ascending order.
    public static void printDivisorsSorted(int n) {
        for (int i = 1; (long) i * i <= n; i++) {
            if (n % i == 0) {
                System.out.print(i + " ");
            }
        }
        // As i decreases, n / i increases. Skip a square root printed above.
        for (int i = (int) Math.sqrt(n); i >= 1; i--) {
            if (n % i == 0 && i != n / i) {
                System.out.print((n / i) + " ");
            }
        }
    }

    public static void main(String[] args) {

        int[] testCases = {
                1, 2, 7, 12, 16, 25, 36, 100
        };

        for (int n : testCases) {

            System.out.print(n + " -> ");
            printDivisorsBruteForce(n);
            printDivisorsOptimized(n);
            printDivisorsSqrt(n);
            printDivisorsSorted(n);
            System.out.println();

        }
    }
}