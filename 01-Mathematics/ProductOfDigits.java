/**
 * Problem: Product of Digits
 * Difficulty: Easy
 * Topic: Digit Manipulation
 *
 * Given a non-negative integer n, return the product of all its digits.
 * 
 * Approach:
 * Extract the last digit using modulo 10 and
 * multiply it to the running product.
 * Remove the last digit using integer division
 * by 10 and repeat until the number becomes zero.
 *
 * Time and Space Complexity-
 * Iterative Approach:
 * Time Complexity: O(log n)
 * Space Complexity: O(1)
 *
 * Recursive Approach:
 * Time Complexity: O(log n)
 * Space Complexity: O(log n)
 *
 * Best Case: O(1)
 * When the input is a single digit or
 * the last digit is zero.
 */
 

public class ProductOfDigits {

    public static int productOfDigitsIterative(int n) {

        // Approach 1: While loop
        if (n < 10)
            return n;
        int product = 1; // 1 is multiplicative identity
        while (n > 0) {
            int digit = n % 10;
            if(digit == 0) return  0; // early termination
            product *= digit;
            n /= 10;
        }

        return product;
    }

    public static int productOfDigitsRecursive(int n) {

        // Approach 2: Recursion
        if (n < 10)
            return n;
        int digit = n % 10;
        if(digit == 0) return 0;
        return digit * productOfDigitsRecursive(n / 10);
    }

    public static void main(String[] args) {

        int[] testCases = { 234, 105, 7, 0, 9999 };

        for (int n : testCases) {
            System.out.println(productOfDigitsIterative(n));

            System.out.println(productOfDigitsRecursive(n));
            System.out.println();
        }
    }
}