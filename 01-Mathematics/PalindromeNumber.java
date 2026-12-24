/**
 * Problem: Palindrome Number
 * Platform: LeetCode
 * Problem Number: 9
 * Difficulty: Easy
 * Topic: Mathematics and Digit Manipulation
 *
 * Given an integer x, determine whether
 * it reads the same forwards and backwards.
 */

public class PalindromeNumber {

    /**
     * Approach 1: Full Reversal
     *
     * Preserve the original number.
     * Reverse all digits using arithmetic operations.
     * Compare the reversed number with the original.
     * Use long to prevent integer overflow.
     *
     * Time Complexity: O(log n)
     * Space Complexity: O(1)
     */

    public static boolean isPalindromeFull(int x) {

        if (x < 0) {
            return false;
        }

        int originalNum = x;
        long reversedNum = 0;

        while (x > 0) {

            int digit = x % 10;

            reversedNum = reversedNum * 10 + digit;

            x /= 10;
        }

        return originalNum == reversedNum;
    }

    /**
     * Approach 2: Half Reversal
     *
     * Reject negative numbers and positive
     * numbers ending in zero.
     * Reverse approximately half of the digits.
     * Compare both halves while accounting
     * for odd and even digit counts.
     *
     * Time Complexity: O(log n)
     * Space Complexity: O(1)
     */

    public static boolean isPalindromeOptimized(int x) {

        if (x < 0 || (x % 10 == 0 && x != 0)) {
            return false;
        }

        int reversedHalf = 0;

        while (x > reversedHalf) {

            int digit = x % 10;

            reversedHalf = reversedHalf * 10 + digit;

            x /= 10;
        }

        return x == reversedHalf ||
                x == reversedHalf / 10;
    }

    public static void main(String[] args) {

        int[] testCases = {
                121,
                -121,
                10,
                0,
                7,
                1221,
                12321,
                12345,
                2147483647
        };

        for (int x : testCases) {

            System.out.println("Input: " + x);

            System.out.println(
                    "Full Reversal: " + isPalindromeFull(x));

            System.out.println(
                    "Half Reversal: " + isPalindromeOptimized(x));

            System.out.println();
        }
    }
}