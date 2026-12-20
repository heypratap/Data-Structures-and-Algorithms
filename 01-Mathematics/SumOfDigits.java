/**
 * Problem: Sum of Digits
 * Difficulty: Easy
 * Topic: Digit Manipulation
 *
 * Given a non-negative integer n, 
 * return the sum of all its digits.
 *
 *
 * Approach:
 * Extract the last digit using modulo 10 and
 * add it to the running sum.
 * Remove the last digit using integer division
 * by 10 and repeat until the number becomes zero.
 *

 * Time Complexity: O(log n) for positive n
 * Space Complexity: O(1)
 */



public class SumOfDigits {

    public static int sumOfDigitsIterative(int n) {

        // Approach 1: While loop
        int sum = 0; // 0 is additive identity
        while (n > 0) {
            int digit = n % 10;
            sum += digit;
            n /= 10;
        }
        return sum;

    }

    // Approach 2: Recursion
    public static int sumOfDigitsRecursive(int n) {
        if (n == 0)
            return 0;
        return (n % 10) + sumOfDigitsRecursive(n / 10);
    }

    public static void main(String[] args) {

        System.out.println(sumOfDigitsIterative(5832));
        System.out.println(sumOfDigitsRecursive(10005));
        System.out.println(sumOfDigitsIterative(0));
        System.out.println(sumOfDigitsRecursive(99999));
    }
}