
/**
 * Problem: Frequency of Digits
 * Difficulty: Easy
 * Topic: Digit Manipulation and Frequency Arrays
 */
public class DigitFrequency {

    /**
     * Problem 1: Count the frequency of a given digit.
     *
     * Approach:
     * Extract each digit using modulo 10.
     * Compare it with the target digit.
     * Increment the counter whenever they match.
     * Remove the processed digit using integer division.
     *
     * Time Complexity: O(log n) for positive n
     * Space Complexity: O(1)
     */
    public static int countFrequency(int n, int d) {

        int count = 0;

        do {
            int digit = n % 10;

            if (digit == d) {
                count++;
            }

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