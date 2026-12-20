/**
 * Problem: Subtract the Product and Sum of Digits
 * LeetCode: 1281
 * Difficulty: Easy
 * Topic: Mathematics
 *
 * Approach:
 * Extract each digit using modulo 10.
 * Calculate the sum and product in a single traversal.
 * Remove each processed digit using integer division.
 * Return the difference between product and sum.
 *
 * Time Complexity: O(log n)
 * Space Complexity: O(1)
 */

public class SubtractProductAndSum {
    public static  int subtractProductAndSum(int n) {

        int sum = 0;
        int product = 1;
        while (n > 0) {
            int digit = n % 10;
            sum += digit;
            product *= digit;
            n /= 10;
        }
        return product - sum;

    }
    public static void main(String[] args) {

        System.out.println(subtractProductAndSum(234));
        System.out.println(subtractProductAndSum(4421));
    
    }

}

