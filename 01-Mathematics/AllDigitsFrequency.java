import java.util.Arrays;

/**
 * Problem: Frequency of Digits
 * Difficulty: Easy
 * Topic: Digit Manipulation and Frequency Arrays
 */

/**
 * Problem: Count the frequency of all digits.
 *
 * Approach:
 * Create a frequency array of size 10.
 * Extract each digit using modulo 10.
 * Use the digit as an array index.
 * Increment its corresponding frequency.
 *
 * Time Complexity: O(log n) for positive n
 * Space Complexity: O(1)
 */
/**
 * AllDigitsFrequency
 */
public class AllDigitsFrequency {

    public static int[] countAllDigits(int n) {

        int[] frequency = new int[10];

        do {
            int digit = n % 10;

            frequency[digit]++;

            n /= 10;

        } while (n > 0);

        return frequency;
    }

    public static void main(String[] args) {

        int[] testCases = { 1223342, 1000200, 0, 99999 };

        for (int n : testCases) {
            System.out.println(
                    n + " -> " + Arrays.toString(countAllDigits(n)));
        }
    }
}