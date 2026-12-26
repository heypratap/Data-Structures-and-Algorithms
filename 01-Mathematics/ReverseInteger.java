/**
 * Problem: Reverse Integer
 * Platform: LeetCode
 * Problem Number: 7
 * Difficulty: Medium
 * Topic: Mathematics and Integer Overflow
 *
 * Approach:
 * Extract the last digit using modulo 10.
 * Check whether appending the digit would
 * exceed the signed 32-bit integer range.
 * Return zero if overflow is possible.
 * Otherwise, append the extracted digit
 * and remove it from the original number.
 *
 * Time Complexity: O(log |x|) for non-zero x
 * Space Complexity: O(1)
 */

public class ReverseInteger {

    public static int reverse(int x) {

        int reverseNum = 0;

        while (x != 0) {

            int lastDigit = x % 10;

            // Check positive overflow
            if (reverseNum > Integer.MAX_VALUE / 10 ||
                (reverseNum == Integer.MAX_VALUE / 10 &&
                 lastDigit > Integer.MAX_VALUE % 10)) {

                return 0;
            }

            // Check negative overflow
            if (reverseNum < Integer.MIN_VALUE / 10 ||
                (reverseNum == Integer.MIN_VALUE / 10 &&
                 lastDigit < Integer.MIN_VALUE % 10)) {

                return 0;
            }

            reverseNum = reverseNum * 10 + lastDigit;

            x /= 10;
        }

        return reverseNum;
    }

    public static void main(String[] args) {

        int[] testCases = {
            123,
            -123,
            120,
            -120,
            0,
            1534236469,
            1463847412,
            Integer.MAX_VALUE,
            Integer.MIN_VALUE
        };

        for (int x : testCases) {

            System.out.println(
                x + " -> " + reverse(x)
            );
        }
    }
}