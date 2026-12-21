/**
 * Problem: Largest and Smallest Digit
 * Difficulty: Easy
 * Topic: Digit Manipulation
 *
 * Approach:
 * Initialize the largest digit to 0 and the smallest to 9.
 * Extract each digit using modulo 10.
 * Update the minimum and maximum accordingly.
 * Terminate early if both 0 and 9 are found.
 * Remove the processed digit using integer division.
 *
 * Time Complexity:
 * Best Case: O(1)
 * Worst Case: O(log n)
 *
 * Space Complexity: O(1)
 */

import java.util.Arrays;

public class LargestSmallestDigit {

    public static int[] findLargestSmallest(int n) {

        if (n == 0)
            return new int[] { 0, 0 };
        int largest = 0;
        int smallest = 9;
        while (n > 0) {
            int digit = n % 10;
            if (smallest > digit) {
                smallest = digit;
            }
            if (largest < digit) {
                largest = digit;
            }
            if (largest == 9 && smallest == 0) {
                break;
            }

            n /= 10;
        }
        return new int[] { largest, smallest };

    }

    public static void main(String[] args) {

        int[] testCases = { 5832, 10293, 7777, 0, 5 };

        for (int n : testCases) {
            System.out.println(
                    Arrays.toString(findLargestSmallest(n)));
        }
    }
}