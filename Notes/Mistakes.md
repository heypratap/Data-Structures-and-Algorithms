# DSA — Mistakes and Learnings

A collection of mistakes I made while solving DSA problems,
their corrections, alternative approaches and important
concepts to remember during interview preparation.

- Language: Java
- Started: 14 December 2026
- Last Updated: 25 December 2026
- Problems Solved: 11
- Mistakes Documented: 20
- Current Topic: Mathematics

---

## Table of Contents

1. [Time Complexity](#1-time-complexity)
2. [Space Complexity](#2-space-complexity)
3. [Mathematics and Digit Manipulation](#3-mathematics-and-digit-manipulation)
4. [Recursion](#4-recursion)
5. [Java Specific Mistakes](#5-java-specific-mistakes)
6. [Important Mathematical Patterns](#6-important-mathematical-patterns)
7. [Code Quality Improvements](#7-code-quality-improvements)
8. [Problem-Solving Checklist](#8-problem-solving-checklist)
9. [Key Takeaways](#9-key-takeaways)
10. [Solution Index](#solution-index)

---

## 1. Time Complexity

### Mistake 01 — Assuming every single loop runs N times

Initially, I assumed that a single loop always has O(n)
time complexity.

```java
for (long i = 1; i <= n; i *= 2) {
    System.out.println(i);
}
```

#### Correction

The value of i doubles after every iteration.

For n = 16, the values are:

```text
1, 2, 4, 8, 16
```

Total iterations = 5

Time Complexity: O(log n)

For positive n, assuming no integer overflow,
the number of iterations is:

$$
\lfloor \log_2(n) \rfloor + 1
$$

#### Learning

Always analyze four components of a loop.

- Initialization
- Termination condition
- Update statement
- Operations inside the loop

#### Common Loop Complexities

| Update Statement | Time Complexity |
|------------------|-----------------|
| i++ | O(n) |
| i += 2 | O(n) |
| i += 5 | O(n) |
| i *= 2 | O(log n) |
| i *= 3 | O(log n) |
| i /= 2 | O(log n) |
| i /= 10 | O(log n) |

These complexities assume suitable starting values,
termination conditions and constant work per iteration.

---

### Mistake 02 — Infinite loop due to incorrect initialization

```java
for (int i = 0; i < n; i *= 2) {
    System.out.println(i);
}
```

#### Problem

Multiplying zero by any number always produces zero.

The loop never progresses for positive n.

#### Correction

```java
for (long i = 1; i < n; i *= 2) {
    System.out.println(i);
}
```

#### Learning

- Ensure the update statement progresses towards termination.
- An infinite loop does not necessarily consume increasing memory.
- Consider integer overflow when multiplying loop variables.
- Always perform a dry run for unusual update conditions.

---

### Learning — Nested Loops

```java
for (int i = 0; i < n; i++) {

    for (long j = 1; j <= n; j *= 2) {
        System.out.println(j);
    }
}
```

For n = 32:

- Outer loop executes 32 times.
- Inner loop executes 6 times per outer iteration.
- Total print operations = 32 × 6 = 192.

Time Complexity: O(n log n)

#### Learning

- Nested loops do not always have O(n²) complexity.
- Analyze the number of iterations of each loop.
- Check whether the inner loop depends on the outer loop.

---

### Learning — Sequential Loops

```java
while (temp > 0) {
    temp /= 10;
    digitCount++;
}

while (n > 0) {
    sum += n % 10;
    n /= 10;
}
```

Both loops execute independently and sequentially.

$$
O(\log n) + O(\log n)
$$

$$
= O(2\log n)
$$

$$
= O(\log n)
$$

#### Learning

- Add the complexities of sequential operations.
- Ignore constant factors during asymptotic analysis.
- Consider the dominant term when simplifying complexity.

---

### Learning — Function Calls Inside Loops

```java
while (temp > 0) {

    int digit = temp % 10;

    sum += power(digit, digitCount);

    temp /= 10;
}
```

The time complexity also depends on the implementation
of the power function.

```java
public static long power(int base, int exponent) {

    long result = 1;

    for (int i = 0; i < exponent; i++) {
        result *= base;
    }

    return result;
}
```

Let d represent the number of digits.

- Outer loop executes d times.
- The power function performs d multiplications per call.
- Total multiplications in the worst case = d × d.

$$
O(d^2)
$$

Since d grows logarithmically with n:

$$
O((\log n)^2)
$$

#### Learning

Always analyze the cost of methods called inside loops.

### Complexity Calculation Rules

| Pattern | Calculation |
|---------|-------------|
| Sequential operations | Add complexities |
| Independent nested loops | Multiply iteration counts |
| Dependent nested loops | Calculate total iterations |
| Function inside a loop | Include the cost of each function call |
| Constant factors | Ignore during simplification |
| Multiple growth terms | Keep the dominant term |

---

## 2. Space Complexity

### Mistake 03 — Ignoring recursive call stack memory

I initially documented O(1) space complexity for both
iterative and recursive digit manipulation solutions.

#### Example

```java
public static int sumOfDigits(int n) {

    if (n == 0) {
        return 0;
    }

    return (n % 10) + sumOfDigits(n / 10);
}
```

#### Correction

Every active recursive call requires a stack frame.

For n = 5832:

```mermaid
flowchart TD
    A["sumOfDigits(5832)"] --> B["sumOfDigits(583)"]
    B --> C["sumOfDigits(58)"]
    C --> D["sumOfDigits(5)"]
    D --> E["sumOfDigits(0)"]
    E --> F["Base case returns 0"]
```

Maximum active calls = 5

| Approach | Time Complexity | Auxiliary Space |
|----------|-----------------|-----------------|
| Iterative | O(log n) | O(1) |
| Recursive | O(log n) | O(log n) |

#### Learning

Always include the maximum recursive call stack depth
when calculating auxiliary space complexity.

---

### Learning — Fixed-Size Arrays

```java
int[] arr = new int[2];
```

This requires O(1) space because the array size
does not depend on the input.

| Declaration | Space Complexity |
|-------------|------------------|
| int[2] | O(1) |
| int[10] | O(1) |
| int[26] | O(1) |
| int[100] | O(1) |
| int[256] | O(1) |
| int[n] | O(n) |
| int[2 * n] | O(n) |
| int[n][n] | O(n²) |

#### Learning

- Space complexity measures memory growth relative to input size.
- O(10), O(26) and O(256) simplify to O(1).
- A large fixed-size array still has constant space complexity.
- Constant space does not necessarily mean low memory usage.

---

### Learning — Multiple Fixed-Size Arrays

```java
long[] powers = new long[10];
boolean[] calculated = new boolean[10];
```

Both arrays have a fixed length independent of the input.

$$
O(10) + O(10) = O(20) = O(1)
$$

The number of arrays alone does not determine space complexity.

---

## 3. Mathematics and Digit Manipulation

### Problem 01 — Count Digits

[View Solution](../01-Mathematics/CountDigits.java)

#### Important Edge Case

Input: 0

Expected Output: 1

A standard while loop with the condition `n > 0`
will never execute when n is zero.

#### Approach 1 — Explicit Condition

```java
if (n == 0) {
    return 1;
}
```

#### Approach 2 — Do-While Loop

```java
int count = 0;

do {
    count++;
    n /= 10;
} while (n > 0);
```

#### Approach 3 — Mathematical Formula

For positive integers:

$$
Digits = \lfloor \log_{10}(n) \rfloor + 1
$$

```java
if (n == 0) {
    return 1;
}

return (int) Math.log10(n) + 1;
```

#### Learning

- Zero is a single-digit number.
- A do-while loop executes at least once.
- Integer division by 10 removes the last digit.
- Logarithmic formulas require special handling for zero.
- Floating-point calculations may introduce precision limitations.

#### Complexity

| Approach | Time | Space |
|----------|------|-------|
| While Loop | O(log n) | O(1) |
| Do-While Loop | O(log n) | O(1) |
| Math.log10 with fixed-width inputs | O(1) | O(1) |

---

### Problem 02 — Sum of Digits

[View Solution](../01-Mathematics/SumOfDigits.java)

#### Mistake 04 — Redundant condition

```java
int sum = 0;

if (n == 0) {
    return 0;
}
```

#### Correction

```java
int sum = 0;

while (n > 0) {
    sum += n % 10;
    n /= 10;
}

return sum;
```

The initial value of sum already handles zero.

#### Recursive Approach

```java
public static int sumOfDigits(int n) {

    if (n == 0) {
        return 0;
    }

    return (n % 10) + sumOfDigits(n / 10);
}
```

#### Learning

- Avoid unnecessary conditions.
- Initialize the sum with zero.
- Zero is the additive identity.
- Recursive solutions require a valid base case.

$$
x + 0 = x
$$

#### Complexity

| Approach | Time | Auxiliary Space |
|----------|------|-----------------|
| Iterative | O(log n) | O(1) |
| Recursive | O(log n) | O(log n) |

---

### Problem 03 — Product of Digits

[View Solution](../01-Mathematics/ProductOfDigits.java)

#### Mistake 05 — Overlapping conditions

```java
if (n == 0) {
    return 0;
}

if (n < 10) {
    return n;
}
```

#### Correction

```java
if (n < 10) {
    return n;
}
```

The second condition already handles zero for
non-negative inputs.

#### Learning

Always check whether an existing condition covers
another condition.

---

#### Mistake 06 — Missing early termination

Once a zero digit is encountered, the final product
will always be zero.

#### Optimization

```java
int digit = n % 10;

if (digit == 0) {
    return 0;
}
```

#### Example

Input: 987654302

| Approach | Iterations |
|----------|------------|
| Original | 9 |
| Optimized | 2 |

#### Learning

- Initialize the product with one.
- One is the multiplicative identity.
- Zero makes the entire product zero.
- Use early termination when the final answer is guaranteed.

$$
x \times 1 = x
$$

$$
x \times 0 = 0
$$

#### Recursive Base Case

```java
if (n < 10) {
    return n;
}
```

Returning zero after removing every digit would
incorrectly make every product zero.

#### Complexity

| Approach | Best Time | Worst Time | Auxiliary Space |
|----------|-----------|------------|-----------------|
| Iterative | O(1) | O(log n) | O(1) |
| Recursive | O(1) | O(log n) | O(log n) |

---

### Problem 04 — Subtract the Product and Sum of Digits

[View Solution](../01-Mathematics/SubtractProductAndSum.java)

[LeetCode 1281](https://leetcode.com/problems/subtract-the-product-and-sum-of-digits-of-an-integer/)

#### Learning — Single Traversal

Calculate both the sum and product during the same traversal.

```java
int sum = 0;
int product = 1;

while (n > 0) {

    int digit = n % 10;

    sum += digit;
    product *= digit;

    n /= 10;
}

return product - sum;
```

#### Important Observation

Early termination after encountering zero would
produce an incorrect result in general.

```text
Input: 105

Product = 1 × 0 × 5 = 0
Sum = 1 + 0 + 5 = 6

Result = 0 - 6 = -6
```

The remaining digits are still required to calculate the sum.

#### Learning

- Combine independent calculations in a single traversal.
- Avoid repeated digit extraction.
- Combining compatible loops is called loop fusion.
- Apply early termination only when the remaining input
  cannot change the final result.

#### Complexity

| Time Complexity | Space Complexity |
|-----------------|------------------|
| O(log n) | O(1) |

---

### Problem 05 — Count Even and Odd Digits

[View Solution](../01-Mathematics/CountEvenOddDigits.java)

#### Important Edge Case

Input: 0

Expected Output: [1, 0]

Zero is an even digit.

#### Approach 1 — Modulo Operator

```java
if (digit % 2 == 0) {
    evenCount++;
} else {
    oddCount++;
}
```

#### Approach 2 — Bitwise AND

```java
if ((digit & 1) == 0) {
    evenCount++;
} else {
    oddCount++;
}
```

#### Understanding Binary Parity

| Decimal | Binary | Last Bit | Type |
|---------|--------|----------|------|
| 0 | 0000 | 0 | Even |
| 1 | 0001 | 1 | Odd |
| 2 | 0010 | 0 | Even |
| 3 | 0011 | 1 | Odd |
| 4 | 0100 | 0 | Even |
| 5 | 0101 | 1 | Odd |
| 6 | 0110 | 0 | Even |
| 7 | 0111 | 1 | Odd |
| 8 | 1000 | 0 | Even |
| 9 | 1001 | 1 | Odd |

#### Learning

- Every even integer has a least significant bit of 0.
- Every odd integer has a least significant bit of 1.
- Both approaches require O(1) time per digit.
- Returning an array of size two requires constant space.
- A do-while loop can handle the zero edge case automatically.

#### Complexity

| Time Complexity | Space Complexity |
|-----------------|------------------|
| O(log n) | O(1) |

---

### Problem 06 — Largest and Smallest Digit

[View Solution](../01-Mathematics/LargestSmallestDigit.java)

#### Correct Initialization

```java
int largest = 0;
int smallest = 9;
```

Decimal digits always lie between 0 and 9.

#### Incorrect Initialization

```java
int largest = 0;
int smallest = 0;
```

The smallest value would remain zero even when
the input does not contain zero.

#### Example

```text
Input: 5832

Incorrect Output: [8, 0]
Correct Output: [8, 2]
```

#### Mistake 07 — Missing early termination opportunity

Initially, I considered only the zero input when
thinking about early termination.

#### Correction

```java
if (largest == 9 && smallest == 0) {
    break;
}
```

Once both extreme values are found, no remaining
digit can change the result.

#### Example

Input: 876543209

| Approach | Iterations |
|----------|------------|
| Original | 9 |
| Optimized | 2 |

#### Learning

- Understand the possible range of input values.
- Initialize minimum and maximum variables carefully.
- Use independent comparisons when both values may
  need updating during the same iteration.
- Stop processing when the best possible result is guaranteed.

#### Alternative Initialization for Arrays

```java
int largest = Integer.MIN_VALUE;
int smallest = Integer.MAX_VALUE;
```

For a non-empty array:

```java
int largest = arr[0];
int smallest = arr[0];
```

#### Complexity

| Best Case | Worst Case | Space |
|-----------|------------|-------|
| O(1) | O(log n) | O(1) |

---

### Problem 07 — Frequency of a Digit

[View Solution](../01-Mathematics/DigitFrequency.java)

#### Mistake 11 — Confusing edge cases with early termination

Initially, I considered handling n = 0 and d = 0
as an opportunity for early termination.

```java
if (n == 0 && d == 0) {
    return 1;
}
```

This handles a special input before the traversal begins.

While counting occurrences, the remaining digits may
contain additional matches.

#### Correct Approach

```java
int count = 0;

do {
    int digit = n % 10;

    if (digit == d) {
        count++;
    }

    n /= 10;

} while (n > 0);

return count;
```

#### Learning

- Searching for existence can stop after the first match.
- Counting occurrences generally requires a complete traversal.
- Edge case handling and early termination serve different purposes.

#### Comparison

| Problem | Early Termination |
|---------|-------------------|
| Product of Digits | When a zero digit is found |
| Largest and Smallest Digit | When both 0 and 9 are found |
| Frequency of a Digit | Generally requires complete traversal |
| Check if a Digit Exists | When the first match is found |
| Palindrome Number | Negative input or positive input ending in zero |
| Armstrong Number | When the running sum exceeds the original number |

---

#### Mistake 12 — Confusion about fixed-size array complexity

Initially, I considered an array of size 10 to have
O(n) or O(10) space complexity.

```java
int[] frequency = new int[10];
```

#### Correction

The size of the array remains constant regardless of
the number of digits in the input.

$$
O(10) = O(1)
$$

#### Learning

- Fixed-size arrays require constant space.
- Consider whether the array size depends on input size.
- Constant memory usage can still involve multiple variables.

---

### Problem 08 — Frequency of All Digits

[View Solution](../01-Mathematics/DigitFrequency.java)

#### Mistake 13 — Redundant zero check inside a do-while loop

While implementing digit frequency counting, I added
an explicit condition inside a do-while loop.

```java
if (n == 0 && d == 0) {
    return 1;
}
```

#### Correction

A do-while loop already processes the input at least once.

```java
do {
    int digit = n % 10;

    if (digit == d) {
        count++;
    }

    n /= 10;

} while (n > 0);
```

This automatically handles zero correctly.

#### Learning — Direct Addressing

When values belong to a small, known range,
they can be used directly as array indices.

```java
public static int[] countAllDigits(int n) {

    int[] frequency = new int[10];

    do {
        int digit = n % 10;

        frequency[digit]++;

        n /= 10;

    } while (n > 0);

    return frequency;
}
```

#### Dry Run

Input: 1223342

| Extracted Digit | Operation | Frequency |
|-----------------|-----------|-----------|
| 2 | frequency[2]++ | 1 |
| 4 | frequency[4]++ | 1 |
| 3 | frequency[3]++ | 1 |
| 3 | frequency[3]++ | 2 |
| 2 | frequency[2]++ | 2 |
| 2 | frequency[2]++ | 3 |
| 1 | frequency[1]++ | 1 |

Final frequency array:

```text
[0, 1, 3, 2, 1, 0, 0, 0, 0, 0]
```

#### Why is this safe?

- Every decimal digit belongs to the range 0 to 9.
- An array of length 10 has valid indices from 0 to 9.
- Every extracted digit is a valid index for non-negative inputs.

#### Frequency Array Patterns

| Data | Array Size | Index Expression |
|------|------------|------------------|
| Decimal digits | 10 | digit |
| Lowercase English letters | 26 | ch - 'a' |
| Uppercase English letters | 26 | ch - 'A' |
| ASCII characters | 128 | ch |
| Integers from 0 to 100 | 101 | num |

#### Complexity

| Operation | Complexity |
|-----------|------------|
| Building frequency array | O(log n) |
| Updating frequency | O(1) |
| Accessing frequency | O(1) |
| Auxiliary space | O(1) |

#### Future Applications

- Finding duplicates
- Character frequency counting
- Checking anagrams
- Finding missing elements
- Finding the most frequent element
- Sliding window problems
- Hashing
- Caching repeated calculations

---

### Problem 09 — Reverse a Number

[View Solution](../01-Mathematics/ReverseNumber.java)

#### Mistake 14 — Assuming Math.abs() alone handles negative numbers

Initially, I suggested converting negative numbers
to positive numbers using Math.abs() before reversal.

#### Problem

- The original sign must be preserved.
- Math.abs(Integer.MIN_VALUE) cannot produce a positive int.
- An additional sign restoration step would be required.

#### Alternative Approach

```java
public static int reverseNumber(int n) {

    int reversedNumber = 0;

    while (n != 0) {

        int digit = n % 10;

        reversedNumber = reversedNumber * 10 + digit;

        n /= 10;
    }

    return reversedNumber;
}
```

This supports negative inputs when the reversed
result fits within the integer range.

#### Dry Run — Positive Number

Input: 12345

| Input | Digit | Calculation | Reversed Number |
|-------|-------|-------------|-----------------|
| 12345 | 5 | 0 × 10 + 5 | 5 |
| 1234 | 4 | 5 × 10 + 4 | 54 |
| 123 | 3 | 54 × 10 + 3 | 543 |
| 12 | 2 | 543 × 10 + 2 | 5432 |
| 1 | 1 | 5432 × 10 + 1 | 54321 |

#### Dry Run — Negative Number

Input: -1234

| Input | Digit | Reversed Number |
|-------|-------|-----------------|
| -1234 | -4 | -4 |
| -123 | -3 | -43 |
| -12 | -2 | -432 |
| -1 | -1 | -4321 |

#### Learning — Number Reconstruction

```java
reversedNumber = reversedNumber * 10 + digit;
```

- Multiplying by 10 shifts decimal digits to the left.
- Adding a digit places it in the units position.
- Trailing zeros disappear naturally during reversal.
- Java integer division truncates towards zero.
- A non-zero remainder follows the dividend's sign.
- Using `n != 0` allows traversal of negative numbers.

#### Handling Trailing Zeros

```text
Input: 1200

Step 1: 0 × 10 + 0 = 0
Step 2: 0 × 10 + 0 = 0
Step 3: 0 × 10 + 2 = 2
Step 4: 2 × 10 + 1 = 21

Output: 21
```

#### Learning — Integer Overflow Analysis

For inputs between 0 and 1,000,000,000:

| Property | Value |
|----------|------:|
| Maximum possible reversed number | 999999999 |
| Integer.MAX_VALUE | 2147483647 |

Integer overflow cannot occur under these constraints.

For unrestricted 32-bit integer inputs, the reversed
number may exceed the integer range and requires
explicit overflow handling.

#### Complexity

| Type | Complexity |
|------|------------|
| Time | O(log n) for positive n |
| Auxiliary Space | O(1) |

---

### Problem 10 — Palindrome Number

[View Solution](../01-Mathematics/PalindromeNumber.java)

[LeetCode 9](https://leetcode.com/problems/palindrome-number/)

#### Mistake 15 — Assuming positive numbers ending in zero can be palindromes

Initially, I assumed that a positive integer ending
in zero could be a palindrome.

#### Correction

A positive integer ending in zero would need to
start with zero to be a palindrome.

Leading zeros have no effect on an integer's value.

| Input | Reversed | Palindrome |
|-------|----------|------------|
| 10 | 1 | False |
| 120 | 21 | False |
| 1000 | 1 | False |
| 0 | 0 | True |

#### Early Termination

```java
if (x < 0 || (x % 10 == 0 && x != 0)) {
    return false;
}
```

---

#### Mistake 16 — Assuming integer reversal cannot overflow

The previous reverse-number problem had a maximum
input of 1,000,000,000.

This problem accepts the complete signed 32-bit
integer range.

#### Example

```text
Input: 2147483647

Mathematical Reverse: 7463847412

Integer.MAX_VALUE: 2147483647
```

The reversed value exceeds the maximum integer limit.

#### Correction

```java
long reversedNum = 0;
```

#### Full Reversal Approach

```java
public static boolean isPalindromeFull(int x) {

    if (x < 0) {
        return false;
    }

    int originalNumber = x;
    long reversedNumber = 0;

    while (x > 0) {

        int digit = x % 10;

        reversedNumber = reversedNumber * 10 + digit;

        x /= 10;
    }

    return originalNumber == reversedNumber;
}
```

#### Learning

- Always recheck problem constraints.
- Intermediate calculations can overflow.
- Never assume that a reversed integer fits within
  the original data type.

---

#### Mistake 17 — Assuming complete reversal is necessary

Initially, I assumed that detecting a palindrome
requires reversing the complete number.

#### Optimized Approach

Reverse approximately half of the digits and compare
them with the remaining portion.

```java
public static boolean isPalindromeOptimized(int x) {

    if (x < 0 || (x % 10 == 0 && x != 0)) {
        return false;
    }

    int reversedHalf = 0;

    while (x > reversedHalf) {

        int digit = x % 10;

        reversedHalf = reversedHalf * 10 + digit;

        x /= 10;
    }

    return x == reversedHalf ||
           x == reversedHalf / 10;
}
```

#### Algorithm Flow

```mermaid
flowchart TD
    A["Input x"] --> B{"Negative or positive ending in zero?"}
    B -->|Yes| C["Return false"]
    B -->|No| D["Initialize reversedHalf to 0"]
    D --> E{"x greater than reversedHalf?"}
    E -->|Yes| F["Extract last digit"]
    F --> G["Append digit to reversedHalf"]
    G --> H["Remove last digit from x"]
    H --> E
    E -->|No| I{"Both halves equal?"}
    I -->|Yes| J["Return true"]
    I -->|No| K{"Equal after removing middle digit?"}
    K -->|Yes| J
    K -->|No| C
```

#### Even-Length Palindrome

Input: 1221

| Iteration | Remaining Number | Reversed Half |
|-----------|------------------|---------------|
| Initial | 1221 | 0 |
| 1 | 122 | 1 |
| 2 | 12 | 12 |

```java
x == reversedHalf
```

Result: true

#### Odd-Length Palindrome

Input: 12321

| Iteration | Remaining Number | Reversed Half |
|-----------|------------------|---------------|
| Initial | 12321 | 0 |
| 1 | 1232 | 1 |
| 2 | 12 | 12 |

Correction for the complete digit-by-digit traversal:

| Iteration | Remaining Number | Reversed Half |
|-----------|------------------|---------------|
| Initial | 12321 | 0 |
| 1 | 1232 | 1 |
| 2 | 123 | 12 |
| 3 | 12 | 123 |

```java
x == reversedHalf / 10
```

Result: true

The middle digit can be ignored.

#### Complexity Comparison

| Approach | Time | Space |
|----------|------|-------|
| Full Reversal | O(log n) | O(1) |
| Half Reversal | O(log n) | O(1) |

#### Learning

- Full traversal is not always necessary.
- Mathematical properties can simplify algorithms.
- Half reversal avoids integer overflow for int inputs.
- Reducing iterations by a constant factor does
  not change asymptotic complexity.
- The middle digit of an odd-length palindrome can be ignored.

---

### Problem 11 — Armstrong Number

[View Solution](../01-Mathematics/ArmstrongNumber.java)

#### Mathematical Definition

An Armstrong number is a non-negative integer
that equals the sum of its digits raised to
the power of its total number of digits.

If a number contains d digits:

$$
n = \sum_{i=1}^{d} a_i^d
$$

Where each a represents an individual digit.

#### Examples

| Number | Calculation | Result |
|--------|-------------|--------|
| 0 | 0¹ | True |
| 5 | 5¹ | True |
| 153 | 1³ + 5³ + 3³ | True |
| 370 | 3³ + 7³ + 0³ | True |
| 371 | 3³ + 7³ + 1³ | True |
| 407 | 4³ + 0³ + 7³ | True |
| 1634 | 1⁴ + 6⁴ + 3⁴ + 4⁴ | True |
| 9474 | 9⁴ + 4⁴ + 7⁴ + 4⁴ | True |
| 123 | 1³ + 2³ + 3³ | False |

#### Dry Run

Input: 1634

Total digits = 4

| Input | Digit | Power | Running Sum |
|-------|-------|------:|------------:|
| 1634 | 4 | 256 | 256 |
| 163 | 3 | 81 | 337 |
| 16 | 6 | 1296 | 1633 |
| 1 | 1 | 1 | 1634 |

The final sum equals the original number.

---

#### Mistake 18 — Using int for the accumulated sum

Initially, I used an integer variable to accumulate
the powers of individual digits.

```java
int armstrongSum = 0;
```

#### Problem

Consider the input 999999999.

The number contains nine digits.

Each digit contributes:

$$
9^9 = 387420489
$$

The total mathematical sum becomes:

$$
9 \times 387420489 = 3486784401
$$

| Property | Value |
|----------|------:|
| Individual digit power | 387420489 |
| Total sum | 3486784401 |
| Integer.MAX_VALUE | 2147483647 |

The accumulated value exceeds the integer range.

#### Correction

```java
long armstrongSum = 0;
```

#### Learning

- Analyze intermediate calculations separately.
- Individual values may fit inside int while their sum overflows.
- Choose an appropriate data type before performing calculations.
- Consider the maximum possible accumulated value.

---

#### Mistake 19 — Returning long while calculating in int

#### Incorrect Approach

```java
public static long power(int base, int exponent) {

    int result = 1;

    for (int i = 0; i < exponent; i++) {
        result *= base;
    }

    return result;
}
```

#### Example

```text
Input: power(9, 10)

Expected: 3486784401
Actual: -808182895
```

The multiplication takes place using int arithmetic.

The result is converted to long after the overflow
has already occurred.

#### Understanding the Overflow

```mermaid
flowchart TD
    A["Initialize int result = 1"] --> B["Repeated multiplication"]
    B --> C["9⁹ = 387420489"]
    C --> D["Multiply by 9"]
    D --> E["9¹⁰ = 3486784401"]
    E --> F["Exceeds Integer.MAX_VALUE"]
    F --> G["Integer overflow"]
    G --> H["Result becomes -808182895"]
    H --> I["Incorrect value converted to long"]
```

The original helper worked for the given Armstrong
problem constraints, but failed when tested independently
with larger powers.

#### Correct Approach

```java
public static long power(int base, int exponent) {

    long result = 1;

    for (int i = 0; i < exponent; i++) {
        result *= base;
    }

    return result;
}
```

#### Learning

- A method's return type does not determine the data type
  used for intermediate calculations.
- Use long throughout calculations when required.
- Test helper methods independently.
- Even long has a maximum storage limit.

---

#### Mistake 20 — Unnecessary explicit type casting

#### Previous Implementation

```java
armstrongSum += (long) power(digit, digitCount);
```

#### Correction

```java
armstrongSum += power(digit, digitCount);
```

The custom power function already returns long.

#### Learning

| Method | Return Type |
|--------|-------------|
| Math.pow() | double |
| Custom power() | long |

Always check method signatures before performing
explicit type casting.

---

#### Approach 1 — Using Math.pow()

```java
public static boolean isArmstrongMath(int n) {

    if (n < 0) {
        return false;
    }

    if (n < 10) {
        return true;
    }

    int digitCount = 0;
    int temp = n;

    while (temp > 0) {
        temp /= 10;
        digitCount++;
    }

    temp = n;
    long sum = 0;

    while (temp > 0) {

        int digit = temp % 10;

        sum += (long) Math.pow(digit, digitCount);

        if (sum > n) {
            return false;
        }

        temp /= 10;
    }

    return sum == n;
}
```

#### Approach 2 — Custom Exponentiation

```java
public static boolean isArmstrongCustom(int n) {

    if (n < 0) {
        return false;
    }

    if (n < 10) {
        return true;
    }

    int digitCount = 0;
    int temp = n;

    while (temp > 0) {
        temp /= 10;
        digitCount++;
    }

    temp = n;
    long sum = 0;

    while (temp > 0) {

        int digit = temp % 10;

        sum += power(digit, digitCount);

        if (sum > n) {
            return false;
        }

        temp /= 10;
    }

    return sum == n;
}
```

#### Learning — Early Termination

All digit powers are non-negative.

Once the running sum exceeds the original number,
the remaining digits cannot reduce the sum.

```java
if (sum > n) {
    return false;
}
```

Example:

```text
Input: 199

Total digits = 3

First extracted digit = 9

9³ = 729

729 > 199

Return false immediately.
```

---

#### Learning — Function Calls Inside Loops

Let d represent the total number of digits.

Counting digits requires O(d) time.

Processing d digits and calculating each power
using repeated multiplication requires O(d²) time.

| Digits | Power Calls | Multiplications per Call | Total Multiplications |
|--------|-------------|--------------------------|-----------------------|
| 2 | 2 | 2 | 4 |
| 3 | 3 | 3 | 9 |
| 4 | 4 | 4 | 16 |
| 5 | 5 | 5 | 25 |
| 6 | 6 | 6 | 36 |
| 9 | 9 | 9 | 81 |

These counts assume a complete traversal.

Total complexity:

$$
O(d) + O(d^2) = O(d^2)
$$

Since d grows logarithmically with n:

$$
O((\log n)^2)
$$

---

#### Approach 3 — Precomputation and Memoization

Repeated digit powers can be stored in an array.

For example, if a number contains multiple occurrences
of the digit 9, calculating the same power repeatedly
can be avoided.

```java
long[] powers = new long[10];

boolean[] calculated = new boolean[10];
```

Calculate a power only when the digit appears
for the first time.

```java
if (!calculated[digit]) {

    powers[digit] = power(digit, digitCount);

    calculated[digit] = true;
}

sum += powers[digit];
```

#### Complete Cached Approach

```java
public static boolean isArmstrongCached(int n) {

    if (n < 0) {
        return false;
    }

    if (n < 10) {
        return true;
    }

    int digitCount = 0;
    int temp = n;

    while (temp > 0) {
        temp /= 10;
        digitCount++;
    }

    long[] powers = new long[10];
    boolean[] calculated = new boolean[10];

    temp = n;
    long sum = 0;

    while (temp > 0) {

        int digit = temp % 10;

        if (!calculated[digit]) {

            powers[digit] = power(digit, digitCount);

            calculated[digit] = true;
        }

        sum += powers[digit];

        if (sum > n) {
            return false;
        }

        temp /= 10;
    }

    return sum == n;
}
```

#### Understanding the Cache

For a four-digit number, the stored powers would be:

| Digit | Power | Stored Value |
|-------|-------|-------------:|
| 0 | 0⁴ | 0 |
| 1 | 1⁴ | 1 |
| 2 | 2⁴ | 16 |
| 3 | 3⁴ | 81 |
| 4 | 4⁴ | 256 |
| 5 | 5⁴ | 625 |
| 6 | 6⁴ | 1296 |
| 7 | 7⁴ | 2401 |
| 8 | 8⁴ | 4096 |
| 9 | 9⁴ | 6561 |

The lazy caching approach calculates only the
values required by the input.

#### Important Observation

A cached power depends on both the base and exponent.

```text
9⁴ = 6561

9⁵ = 59049
```

A cache created for a four-digit number cannot
be reused directly for a five-digit number.

#### Complexity Comparison

| Approach | Time Complexity | Auxiliary Space |
|----------|-----------------|-----------------|
| Math.pow() using fixed-width model | O(log n) | O(1) |
| Custom Power | O((log n)²) | O(1) |
| Cached Powers | O(log n) | O(1) |

The cached approach calculates at most ten distinct
digit powers because decimal digits range from 0 to 9.

#### Key Takeaways

- Reuse previously calculated results.
- Analyze the cost of helper methods.
- Test helper functions independently.
- Fixed-size caches require constant space.
- Java's ^ operator performs XOR.
- Math.pow() returns a double.
- Initialize repeated multiplication with 1.
- Every non-negative single-digit number is an Armstrong number.

---

## 4. Recursion

### Learning — Importance of a Base Case

Every terminating recursive solution requires:

- A valid base case.
- Progress towards the base case.

#### Incorrect Approach

```java
public static int sumOfDigits(int n) {

    if (n == 0) {
        return 0;
    }

    return (n % 10) + sumOfDigits(n);
}
```

The input remains unchanged for every recursive call.

For non-zero inputs, this eventually causes:

```text
java.lang.StackOverflowError
```

#### Correct Approach

```java
public static int sumOfDigits(int n) {

    if (n == 0) {
        return 0;
    }

    return (n % 10) + sumOfDigits(n / 10);
}
```

### Understanding Stack Unwinding

Input: 5832

```mermaid
flowchart TD
    A["sumOfDigits(5832)"] -->|"2 +"| B["sumOfDigits(583)"]
    B -->|"3 +"| C["sumOfDigits(58)"]
    C -->|"8 +"| D["sumOfDigits(5)"]
    D -->|"5 +"| E["sumOfDigits(0)"]
    E --> F["Returns 0"]
    F --> G["5 + 0 = 5"]
    G --> H["8 + 5 = 13"]
    H --> I["3 + 13 = 16"]
    I --> J["2 + 16 = 18"]
```

### Learning — Choosing the Correct Base Case

| Problem | Base Case | Return Value |
|---------|-----------|--------------|
| Sum of Digits | n == 0 | 0 |
| Product of Digits | n < 10 | n |
| Factorial | n == 0 | 1 |
| Integer Power | exponent == 0 | 1 |

A base case should preserve the mathematical
meaning of the operation.

### Recursive vs Iterative Approaches

| Property | Iteration | Recursion |
|----------|-----------|-----------|
| Repetition | Loops | Function calls |
| Termination | Loop condition | Base case |
| Stack usage for digit traversal | O(1) | O(log n) |
| Common risk | Infinite loop | Stack overflow |
| Additional overhead | Usually lower | Function calls |

### Recursion Checklist

- Identify the smallest valid input.
- Define the base case.
- Break the problem into smaller subproblems.
- Ensure every call progresses towards termination.
- Understand how return values are combined.
- Analyze recursion depth and stack memory.
- Identify repeated subproblems.

---

## 5. Java Specific Mistakes

### Mistake 08 — Assuming multiplication supports short-circuit evaluation

```java
return (n % 10) * productOfDigits(n / 10);
```

Even if the first operand is zero, Java still
evaluates the recursive method call.

#### Example

```java
public static int getNumber() {

    System.out.println("Method executed");

    return 100;
}
```

```java
int result = 0 * getNumber();

System.out.println(result);
```

Output:

```text
Method executed
0
```

#### Learning

| Operator | Short-Circuit Evaluation |
|----------|--------------------------|
| `&&` | Yes |
| `\|\|` | Yes |
| `*` | No |
| `+` | No |
| `&` | No |
| `\|` | No |

Use explicit conditions when unnecessary method
calls need to be avoided.

---

### Mistake 09 — Ignoring problem constraints

While analyzing integer overflow, I considered input
values outside the given constraints.

#### Example

Constraint:

```text
0 <= n <= 1,000,000,000
```

Maximum possible digit product:

```text
999999999

9^9 = 387420489
```

| Property | Value |
|----------|------:|
| Maximum possible product | 387420489 |
| Integer.MAX_VALUE | 2147483647 |

The product fits within the Java int range.

#### Learning

- Read constraints carefully.
- Calculate the maximum possible result.
- Check intermediate calculations.
- Choose the appropriate data type.
- Justify overflow analysis mathematically.

---

### Mistake 10 — Assuming automatic integer promotion during overflow

#### Incorrect Approach

```java
int a = 100000;
int b = 100000;

long result = a * b;
```

Output:

```text
1410065408
```

The multiplication occurs using int arithmetic
before assignment to long.

#### Correct Approach

```java
long result = (long) a * b;
```

Or:

```java
long result = 1L * a * b;
```

Output:

```text
10000000000
```

#### Understanding Casting Order

```java
long result1 = (long) (a * b);
long result2 = (long) a * b;
```

| Expression | Result |
|------------|--------|
| `(long) (a * b)` | Overflow can occur before casting |
| `(long) a * b` | Multiplication happens using long |
| `1L * a * b` | Multiplication happens using long |

#### Learning

Promote at least one operand to long before
multiplication when the result could exceed int limits.

---

### Learning — Negative Numbers

Java integer division truncates towards zero.

```java
-17 / 5    // -3
17 / -5    // -3
-17 % 5    // -2
17 % -5    // 2
```

The non-zero remainder follows the sign of the dividend.

#### Comparison

| Expression | Result |
|------------|-------:|
| 17 / 5 | 3 |
| -17 / 5 | -3 |
| 17 / -5 | -3 |
| -17 / -5 | 3 |
| 17 % 5 | 2 |
| -17 % 5 | -2 |
| 17 % -5 | 2 |
| -17 % -5 | -2 |

---

### Learning — Math.abs() Edge Case

```java
Math.abs(Integer.MIN_VALUE)
```

Output:

```text
-2147483648
```

The positive equivalent of Integer.MIN_VALUE
cannot be represented using int.

#### Safe Approach

```java
long number = Math.abs((long) n);
```

---

### Learning — Math.pow() and Exponentiation

```java
Math.pow(2, 3); // 8.0
Math.pow(5, 2); // 25.0
Math.pow(3, 4); // 81.0
```

Math.pow() returns a double.

#### Incorrect Usage

```java
int result = Math.pow(2, 3);
```

This causes a compilation error because of
the conversion from double to int.

#### Correct Usage for Representable Results

```java
int result = (int) Math.pow(2, 3);
```

Or:

```java
long result = (long) Math.pow(2, 3);
```

Explicit casting does not guarantee that very large
or imprecise floating-point results are correct.

---

### Learning — XOR vs Exponentiation

```java
int result = 5 ^ 3;
```

Output:

```text
6
```

The `^` operator performs bitwise XOR.

| Expression | Result |
|------------|-------:|
| `5 ^ 3` | 6 |
| `Math.pow(5, 3)` | 125.0 |
| `5 * 5 * 5` | 125 |

---

### Java Integer Limits

| Data Type | Size | Minimum | Maximum |
|-----------|------|--------:|--------:|
| byte | 8 bits | -128 | 127 |
| short | 16 bits | -32768 | 32767 |
| int | 32 bits | -2147483648 | 2147483647 |
| long | 64 bits | -9223372036854775808 | 9223372036854775807 |

### Useful Java Constants

```java
Integer.MAX_VALUE
Integer.MIN_VALUE

Long.MAX_VALUE
Long.MIN_VALUE

Short.MAX_VALUE
Short.MIN_VALUE

Byte.MAX_VALUE
Byte.MIN_VALUE
```

---

## 6. Important Mathematical Patterns

### Digit Manipulation

| Operation | Formula |
|-----------|---------|
| Extract last digit | `n % 10` |
| Remove last digit | `n / 10` |
| Append a digit | `n * 10 + digit` |
| Extract last two digits | `n % 100` |
| Remove last two digits | `n / 100` |
| Check even digit | `digit % 2 == 0` |
| Check odd digit | `digit % 2 != 0` |
| Check even using bitwise AND | `(digit & 1) == 0` |
| Check odd using bitwise AND | `(digit & 1) == 1` |
| Reverse number | `reverse = reverse * 10 + digit` |
| Count frequency | `frequency[digit]++` |
| Calculate digit sum | `sum += digit` |
| Calculate digit product | `product *= digit` |
| Calculate digit power | `power(digit, digitCount)` |
| Calculate Armstrong sum | `sum += power(digit, digitCount)` |
| Check full palindrome | `original == reversed` |
| Check even-length palindrome | `x == reversedHalf` |
| Check odd-length palindrome | `x == reversedHalf / 10` |

### Variable Initialization

| Operation | Initial Value |
|-----------|---------------|
| Sum | 0 |
| Product | 1 |
| Counter | 0 |
| Reversed number | 0 |
| Reversed half | 0 |
| Largest decimal digit | 0 |
| Smallest decimal digit | 9 |
| Maximum integer search | Integer.MIN_VALUE |
| Minimum integer search | Integer.MAX_VALUE |
| Frequency array | new int[10] |
| Power calculation | 1L |
| Armstrong sum | 0L |
| Digit power cache | new long[10] |

### Standard Digit Traversal Template

```java
while (n > 0) {

    int digit = n % 10;

    // Process the digit

    n /= 10;
}
```

### Digit Traversal Including Zero

```java
do {

    int digit = n % 10;

    // Process the digit

    n /= 10;

} while (n > 0);
```

### Signed Digit Traversal

```java
while (n != 0) {

    int digit = n % 10;

    // Process the signed digit

    n /= 10;
}
```

### Choosing the Right Loop

| Requirement | Preferred Condition |
|-------------|---------------------|
| Process positive integers | while (n > 0) |
| Process zero at least once | do-while |
| Process positive and negative integers | while (n != 0) |
| Reverse approximately half the digits | while (x > reversedHalf) |
| Repeat an operation a known number of times | for loop |

### Important Optimization Techniques

| Technique | Application |
|-----------|-------------|
| Early Termination | Stop once the answer is guaranteed |
| Loop Fusion | Calculate multiple results in one traversal |
| Direct Addressing | Use values as array indices |
| Half Reversal | Check palindrome using fewer digits |
| Precomputation | Calculate reusable values in advance |
| Memoization | Store results of repeated calculations |
| Mathematical Identity | Initialize variables correctly |
| Constraint Analysis | Choose suitable data types and algorithms |

### Complexity Summary

| Problem | Time Complexity | Auxiliary Space |
|---------|-----------------|-----------------|
| Count Digits | O(log n) | O(1) |
| Sum of Digits - Iterative | O(log n) | O(1) |
| Sum of Digits - Recursive | O(log n) | O(log n) |
| Product of Digits - Iterative | O(log n) | O(1) |
| Product of Digits - Recursive | O(log n) | O(log n) |
| Subtract Product and Sum | O(log n) | O(1) |
| Count Even and Odd Digits | O(log n) | O(1) |
| Largest and Smallest Digit | O(log n) | O(1) |
| Frequency of a Digit | O(log n) | O(1) |
| Frequency of All Digits | O(log n) | O(1) |
| Reverse a Number | O(log n) | O(1) |
| Palindrome - Full Reversal | O(log n) | O(1) |
| Palindrome - Half Reversal | O(log n) | O(1) |
| Armstrong - Math.pow() | O(log n) | O(1) |
| Armstrong - Custom Power | O((log n)²) | O(1) |
| Armstrong - Cached Powers | O(log n) | O(1) |

The table describes worst-case complexity for positive n
under the standard fixed-cost arithmetic model.

---

## 7. Code Quality Improvements

- Use meaningful variable names.
- Use descriptive method names.
- Avoid unnecessary conditions.
- Remove unused code and placeholder comments.
- Maintain consistent indentation.
- Keep documentation consistent with the implementation.
- Use braces for conditional statements.
- Test multiple edge cases.
- Document complexity separately for each approach.
- Prefer readable code over unnecessary shortcuts.
- Keep related approaches in the same Java file.
- Separate problem-solving logic from test cases.
- Extract reusable logic into helper methods.
- Avoid unnecessary type casting.
- Choose appropriate data types for intermediate calculations.
- Test helper methods independently.
- Identify repeated calculations.

### Naming Improvements

| Avoid | Prefer |
|-------|--------|
| numberOfDigit | digitCount |
| countDigits2 | countDigitsDoWhile |
| sumOfDigits2 | sumOfDigitsRecursive |
| productOfDigits2 | productOfDigitsRecursive |
| temp1 | largest |
| temp2 | smallest |
| rev | reversedNumber |
| freq | frequency |
| pow | digitCount |
| armstrongNum | armstrongSum |
| isPalindrome2 | isPalindromeOptimized |
| isArmstrong2 | isArmstrongCustom |

### Standard Documentation Template

```java
/**
 * Problem:
 * Difficulty:
 * Topic:
 * Platform:
 *
 * Problem Statement:
 *
 * Approach:
 *
 * Edge Cases:
 *
 * Time Complexity:
 * Space Complexity:
 */
```

### Standard Java Structure

```java
public class ProblemName {

    public static int solve(int n) {

        // Implement the solution

        throw new UnsupportedOperationException();
    }

    public static void main(String[] args) {

        int[] testCases = {0, 1, 10, 100};

        for (int n : testCases) {

            System.out.println(
                n + " -> " + solve(n)
            );
        }
    }
}
```

Replace the placeholder exception with the actual
implementation before committing the solution.

---

## 8. Problem-Solving Checklist

Before submitting any solution, I use the following checklist.

### Understanding the Problem

- [ ] Have I understood the problem statement?
- [ ] Have I identified the expected input and output?
- [ ] Have I checked the input constraints?
- [ ] Have I considered all important edge cases?

### Choosing an Approach

- [ ] Can I explain the brute-force approach?
- [ ] Can I identify a more efficient approach?
- [ ] Have I selected the appropriate data structure?
- [ ] Have I initialized variables correctly?
- [ ] Have I considered integer overflow?
- [ ] Have I checked intermediate calculations?
- [ ] Have I selected suitable return types?

### Optimization

- [ ] Can I reduce unnecessary operations?
- [ ] Can I solve the problem in a single traversal?
- [ ] Can I apply early termination?
- [ ] Can I reduce auxiliary memory usage?
- [ ] Can I avoid repeated calculations?
- [ ] Can I use precomputation?
- [ ] Can I reuse previously calculated results?
- [ ] Can I solve the problem by processing only part of the input?

### Testing

- [ ] Have I tested the minimum allowed input?
- [ ] Have I tested the maximum allowed input?
- [ ] Have I tested zero where applicable?
- [ ] Have I tested negative numbers where applicable?
- [ ] Have I tested repeated values?
- [ ] Have I tested special cases?
- [ ] Have I performed a manual dry run?
- [ ] Have I tested helper methods independently?
- [ ] Have I checked potential overflow cases?

### Complexity Analysis

- [ ] Have I analyzed time complexity?
- [ ] Have I analyzed auxiliary space complexity?
- [ ] Have I considered recursive call stack memory?
- [ ] Have I analyzed function calls inside loops?
- [ ] Have I considered the cost of built-in methods?
- [ ] Have I simplified the complexity expression?
- [ ] Can I justify my complexity analysis?

### Interview Preparation

- [ ] Can I explain my approach in simple English?
- [ ] Can I explain why my solution works?
- [ ] Can I discuss alternative approaches?
- [ ] Can I explain the trade-offs?
- [ ] Can I answer follow-up questions?
- [ ] Can I explain the importance of input constraints?
- [ ] Can I justify my choice of data types?

### GitHub Documentation

- [ ] Have I documented the solution?
- [ ] Have I used meaningful variable names?
- [ ] Have I removed unnecessary comments?
- [ ] Have I updated README.md?
- [ ] Have I updated PROGRESS.md?
- [ ] Have I documented new mistakes?
- [ ] Have I updated the solution index?
- [ ] Have I written a meaningful commit message?

---

## 9. Key Takeaways

### Problem-Solving Principles

- Correctness comes before optimization.
- Understand the constraints before selecting an approach.
- Always consider edge cases.
- Understand why an algorithm works.
- Analyze the growth of time and space requirements.
- Avoid unnecessary traversals.
- Recognize opportunities for early termination.
- Choose appropriate data types.
- Understand the mathematical properties behind an algorithm.
- Consider intermediate calculations during overflow analysis.
- Analyze the cost of helper methods.
- Reuse previously calculated results when beneficial.
- Practice explaining solutions in simple language.
- Document mistakes immediately after understanding them.

### Personal Mistake Summary

| # | Mistake | Correction |
|---|---------|------------|
| 01 | Assuming every single loop is O(n) | Analyze the update statement |
| 02 | Incorrect loop initialization | Ensure progress towards termination |
| 03 | Ignoring recursion stack memory | Include maximum recursion depth |
| 04 | Redundant zero condition | Understand initial variable values |
| 05 | Overlapping conditions | Combine conditions when possible |
| 06 | Missing early termination | Identify guaranteed final results |
| 07 | Missing min-max optimization | Use known input boundaries |
| 08 | Misunderstanding short-circuit evaluation | Understand operator behavior |
| 09 | Ignoring problem constraints | Analyze maximum possible values |
| 10 | Assuming automatic integer promotion | Cast before multiplication |
| 11 | Confusing edge cases and early termination | Understand their different purposes |
| 12 | Incorrect fixed-array space analysis | Fixed-size arrays require O(1) space |
| 13 | Redundant zero check in do-while | Understand loop execution order |
| 14 | Using Math.abs() alone for reversal | Preserve the sign and consider overflow |
| 15 | Assuming positive numbers ending in zero can be palindromes | Reject positive trailing-zero inputs |
| 16 | Ignoring overflow during integer reversal | Use long or half reversal |
| 17 | Assuming complete reversal is necessary | Compare two halves |
| 18 | Using int for accumulated digit powers | Use long for the running sum |
| 19 | Returning long while calculating in int | Use long for intermediate arithmetic |
| 20 | Unnecessary explicit casting | Check the method return type |

---

## Solution Index

| # | Problem | Difficulty | Solution |
|---|---------|------------|----------|
| 01 | Count Digits | 🟢 Easy | [Java](../01-Mathematics/CountDigits.java) |
| 02 | Sum of Digits | 🟢 Easy | [Java](../01-Mathematics/SumOfDigits.java) |
| 03 | Product of Digits | 🟢 Easy | [Java](../01-Mathematics/ProductOfDigits.java) |
| 04 | Subtract Product and Sum — LC 1281 | 🟢 Easy | [Java](../01-Mathematics/SubtractProductAndSum.java) |
| 05 | Count Even and Odd Digits | 🟢 Easy | [Java](../01-Mathematics/CountEvenOddDigits.java) |
| 06 | Largest and Smallest Digit | 🟢 Easy | [Java](../01-Mathematics/LargestSmallestDigit.java) |
| 07 | Frequency of a Digit | 🟢 Easy | [Java](../01-Mathematics/DigitFrequency.java) |
| 08 | Frequency of All Digits | 🟢 Easy | [Java](../01-Mathematics/DigitFrequency.java) |
| 09 | Reverse a Number | 🟢 Easy | [Java](../01-Mathematics/ReverseNumber.java) |
| 10 | Palindrome Number — LC 9 | 🟢 Easy | [Java](../01-Mathematics/PalindromeNumber.java) |
| 11 | Armstrong Number | 🟢 Easy | [Java](../01-Mathematics/ArmstrongNumber.java) |

---

[Back to Repository](../README.md) | [View Progress](../PROGRESS.md)