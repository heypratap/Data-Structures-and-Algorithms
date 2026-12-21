/**
 * Problem: Frequency of a Digit
 * Difficulty: Easy
 * Topic: Digit Manipulation
 *
 * Approach:
 * Extract the last digit using modulo 10.
 * Compare the extracted digit with the target digit.
 * Increment the counter whenever they match.
 * Remove the processed digit using integer division.
 * Repeat until all digits are processed.
 *
 * Edge Case:
 * If both n and d are zero, return 1.
 *
 * Time Complexity: O(log n) for positive n
 * Space Complexity: O(1)
 */

public class DigitFrequency {

    public static int countFrequency(int n, int d) {

        int count = 0;
        do {
            if (n == 0 && d == 0)
                return 1;
            int digit = n % 10;
            if (digit == d)
                count++;
            n /= 10;

        } while (n > 0);
        return count;

    }

    public static void main(String[] args) {

        System.out.println(countFrequency(1223342, 2));
        System.out.println(countFrequency(1000200, 0));
        System.out.println(countFrequency(98765, 1));
        System.out.println(countFrequency(0, 0));
        System.out.println(countFrequency(0, 5));
    }
}