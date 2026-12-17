/**
 * Problem: Count Digits
 * Difficulty: Easy
 * Topic: Mathematics
 *
 * Given a non-negative integer n, return
 * the total number of digits in it.
 *
 * Approach:
 * Repeatedly divide the number by 10 to remove
 * its last digit and increment the counter.
 *
 * Time Complexity: O(log n) for positive n
 * Space Complexity: O(1)
 */

public class CountDigits {

    // Approach 1: While loop
    public static int countDigitsWhile(int n) {

        if (n == 0) {
            return 1;
        }

        int digitCount = 0;

        while (n > 0) {
            n /= 10;
            digitCount++;
        }

        return digitCount;
    }

    // Approach 2: Do-while loop
    public static int countDigitsDoWhile(int n) {

        int digitCount = 0;

        do {
            n /= 10;
            digitCount++;
        } while (n > 0);

        return digitCount;
    }

    public static void main(String[] args) {

        int[] testCases = {5832, 10005, 7, 0, 1000000000};

        for (int n : testCases) {
            System.out.println("Input: " + n );
            System.out.println("While: " + countDigitsWhile(n));
            System.out.println("Do-while: " + countDigitsDoWhile(n));
            System.out.println();
        }
    }
}