/**
 * Problem: Armstrong Number
 * Difficulty: Easy
 * Topic: Mathematics and Digit Manipulation
 *
 * An Armstrong number is a non-negative integer
 * equal to the sum of its digits raised to the
 * power of its total number of digits.
 *
 * Constraints:
 * 0 <= n <= 10^9
 */

public class ArmstrongNumber {

    // Helper method to count digits
    public static int countDigits(int n) {

        int count = 0;

        do {
            count++;
            n /= 10;
        } while (n > 0);

        return count;
    }

    // Custom power function for non-negative exponents
    // Time Complexity: O(exponent)
    // Space Complexity: O(1)

    public static long power(int base, int exponent) {

        long result = 1;

        for (int i = 0; i < exponent; i++) {
            result *= base;
        }

        return result;
    }

    /**
     * Approach 1: Using Math.pow()
     *
     * Time Complexity: O(log n)
     * Space Complexity: O(1)
     */

    public static boolean isArmstrongMath(int n) {

        if (n < 0) {
            return false;
        }

        if (n < 10) {
            return true;
        }

        int digitCount = countDigits(n);
        int temp = n;
        long sum = 0;

        while (temp > 0) {

            int digit = temp % 10;

            sum += (long) Math.pow(digit, digitCount);

            if (sum > n) {
                return false;
            }

            temp /= 10;
        }

        return sum == n;
    }

    /**
     * Approach 2: Custom Power Function
     *
     * Time Complexity: O((log n)^2)
     * Space Complexity: O(1)
     */

    public static boolean isArmstrongCustom(int n) {

        if (n < 0) {
            return false;
        }

        if (n < 10) {
            return true;
        }

        int digitCount = countDigits(n);
        int temp = n;
        long sum = 0;

        while (temp > 0) {

            int digit = temp % 10;

            sum += power(digit, digitCount);

            if (sum > n) {
                return false;
            }

            temp /= 10;
        }

        return sum == n;
    }

    /**
     * Approach 3: Cached Powers
     *
     * Calculate each distinct digit's power once.
     * Reuse the stored result for repeated digits.
     *
     * Time Complexity: O(log n)
     * Space Complexity: O(1)
     */

    public static boolean isArmstrongCached(int n) {

        if (n < 0) {
            return false;
        }

        if (n < 10) {
            return true;
        }

        int digitCount = countDigits(n);

        long[] powers = new long[10];
        boolean[] calculated = new boolean[10];

        int temp = n;
        long sum = 0;

        while (temp > 0) {

            int digit = temp % 10;

            if (!calculated[digit]) {

                powers[digit] = power(digit, digitCount);

                calculated[digit] = true;
            }

            sum += powers[digit];

            if (sum > n) {
                return false;
            }

            temp /= 10;
        }

        return sum == n;
    }

    public static void main(String[] args) {

        int[] testCases = {
            0, 1, 5, 10, 153, 370,
            371, 407, 1634, 9474,
            1234, 999999999, 1000000000
        };

        for (int n : testCases) {

            System.out.println("Input: " + n);

            System.out.println(
                "Math.pow(): " + isArmstrongMath(n)
            );

            System.out.println(
                "Custom Power: " + isArmstrongCustom(n)
            );

            System.out.println(
                "Cached Powers: " + isArmstrongCached(n)
            );

            System.out.println();
        }
    }
}