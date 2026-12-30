/**
 * Problem: Count Divisors
 * Difficulty: Easy
 * Topic: Math
 *
 * Approach:
 * Brute force: check every number from 1 to n and count those that divide n
 * evenly.
 * Optimized: divisors come in pairs (i, n / i), so only check up to sqrt(n).
 * For each divisor i found, count i and n / i, unless they are the same number.
 *
 * Edge Case:
 * A perfect square has one divisor that pairs with itself (e.g., 36 -> 6 * 6),
 * so it must be counted only once.
 *
 * Time Complexity: O(n) for brute force, O(sqrt(n)) for optimized
 * Space Complexity: O(1)
 */

public class CountDivisors {

    // brute force
    public static int countDivisorsBruteForce(int n) {

        int count = 0;
        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                count++;
            }
        }
        return count;
    }

    // square root optimization
    public static int countDivisorsOptimized(int n) {

        int count = 0;
        for (int i = 1; i * i <= n; i++) {
            if (n % i == 0) {
                if (n / i == i) {
                    count++;
                } else {
                    count += 2;
                }
            }
        }
        return count;
    }

    public static void main(String[] args) {

        int[] testCases = { 1, 2, 7, 12, 16, 25, 36, 100 };

        for (int n : testCases) {
            System.out.println(
                    n + " -> " + countDivisorsBruteForce(n)
                            + " | " + countDivisorsOptimized(n));
        }
    }
}