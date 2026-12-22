/**
 * Problem: Reverse a Number
 * Difficulty: Easy
 * Topic: Digit Manipulation
 *
 * Approach:
 * Extract the last digit using modulo 10.
 * Multiply the reversed number by 10 to shift
 * existing digits one position to the left.
 * Append the extracted digit through addition.
 * Remove the processed digit using integer division.
 *
 * Constraints:
 * 0 <= n <= 10^9
 *
 * Time Complexity: O(log n) for positive n
 * Space Complexity: O(1)
 */

public class ReverseNumber {

    public static int reverseNumber(int n) {

        int reversedNumber = 0;

        while (n != 0) {

            int digit = n % 10;

            reversedNumber = reversedNumber * 10 + digit;

            n /= 10;
        }

        return reversedNumber;
    }

    public static void main(String[] args) {

        int[] testCases = {
            12345, 1200, 10001, 0, 7, 987654321
        };

        for (int n : testCases) {

            System.out.println(
                n + " -> " + reverseNumber(n)
            );
        }
    }
}