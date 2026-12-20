/**
 * Problem: Count Even and Odd Digits
 * Difficulty: Easy
 * Topic: Digit Manipulation
 *
 * Approach:
 * Extract each digit using modulo 10.
 * Check whether the digit is divisible by 2.
 * Increment the corresponding counter.
 * Remove the last digit using integer division.
 * Return both counts in an array.
 *
 * Edge Case:
 * Zero is an even digit.
 *
 * Time Complexity: O(log n) for positive n
 * Space Complexity: O(1)
 */

import java.util.Arrays;

public class CountEvenOddDigits {

    // while
    public static int[] countEvenOdd(int n) {

        if (n == 0) {
            return new int[] { 1, 0 };
        }

        int oddCount = 0;
        int evenCount = 0;

        while (n > 0) {
            int digit = n % 10;
            if (digit % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }

            n /= 10;
        }
        return new int[] { evenCount, oddCount };

    }

    // do-while
    public static int[] countEvenOdd2(int n) {

        int evenCount = 0;
        int oddCount = 0;

        do {
            int digit = n % 10;

            if (digit % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }

            n /= 10;

        } while (n > 0);

        return new int[] { evenCount, oddCount };
    }

    public static void main(String[] args) {

        int[] testCases = { 123456, 102030, 0, 77777 };

        for (int n : testCases) {
            System.out.println(
                    Arrays.toString(countEvenOdd(n)));
                    System.out.println(Arrays.toString(countEvenOdd2(n)));
        }
    }
}