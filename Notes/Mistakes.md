# DSA — Mistakes and Learnings

A collection of mistakes I made while solving DSA problems,
their corrections, alternative approaches and important
concepts to remember during interview preparation.

- Language: Java
- Started: 14 December 2026
- Last Updated: 28 December 2026
- Problems Solved: 13
- Difficulty: 12 Easy · 1 Medium
- Mistakes Documented: 22
- Current Topic: Mathematics

---

[Latest problem — Print All Divisors](#print-divisors) · [All solutions](#solution-index)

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

### Correction

The value of i doubles after every iteration.

For n = 16, the values are:

```text
1, 2, 4, 8, 16
```

Total iterations = 5

Time Complexity: O(log n)

For the general pattern, assuming no integer overflow,
the number of iterations is floor(log₂(n)) + 1.

### Learning

Always analyze four components of a loop.

- Initialization
- Termination condition
- Update statement
- Operations inside the loop

### Common Loop Complexities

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

### Problem

Multiplying zero by any number always produces zero.

The loop never progresses for positive n.

### Correction

```java
for (long i = 1; i < n; i *= 2) {
    System.out.println(i);
}
```

### Learning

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

### Learning

- Nested loops do not always have O(n²) complexity.
- Analyze the number of iterations of each loop.
- Check whether the inner loop depends on the outer loop.

---

### Learning — Sequential Loops

```java
int temp = n;
int digitCount = 0;
int sum = 0;
while (temp > 0) {
    temp /= 10;
    digitCount++;
}
while (n > 0) {
    sum += n % 10;
    n /= 10;
}
```

For a positive number with d digits, each loop makes d passes. Together they run 2d iterations, so the time is O(d), or O(log n).

### Learning — Function Calls Inside Loops

```java
while (temp > 0) {
    int digit = temp % 10;
    sum += power(digit, digitCount);
    temp /= 10;
}
```

The [Armstrong helper](#armstrong) multiplies d times per call. Processing all d digits takes d × d multiplications, giving O(d²) time.

### Complexity Calculation Rules

| Pattern | Calculation |
|---|---|
| Sequential operations | Add their costs |
| Independent nested loops | Multiply iteration counts for a constant-cost body |
| Dependent nested loops | Sum the inner iteration counts |
| Function inside a loop | Include the cost of each call |
| Simplification | Drop constant factors and lower-order terms |

---

## 2. Space Complexity

### Mistake 03 — Ignoring recursive call stack memory

I initially documented O(1) space complexity for both
iterative and recursive digit manipulation solutions.

### Example

```java
public static int sumOfDigits(int n) {

    if (n == 0) {
        return 0;
    }

    return (n % 10) + sumOfDigits(n / 10);
}
```

### Correction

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

### Learning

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

### Learning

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

These arrays always contain twenty entries in total. Their combined space is O(1), regardless of how many digits I process.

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

For example:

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
| Palindrome Number | Negative input or a positive number ending in zero |
| Armstrong Number | The running sum exceeds the input |
| Reverse Integer | Appending the next digit would overflow |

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

Therefore:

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

#### Learning

- Always recheck problem constraints.
- Intermediate calculations can overflow.
- Never assume that a reversed integer fits within
  the original data type.

---

#### Full Reversal Approach

```java
public static boolean isPalindromeFull(int x) {
    if (x < 0) return false;
    int original = x;
    long reversed = 0;
    while (x > 0) {
        reversed = reversed * 10 + x % 10;
        x /= 10;
    }
    return reversed == original;
}
```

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
    A{"Negative or positive ending in zero?"} -->|Yes| B["Return false"]
    A -->|No| C["Set reversedHalf to zero"]
    C --> D{"Is x greater than reversedHalf?"}
    D -->|Yes| E["Move the last digit of x to reversedHalf"]
    E --> D
    D -->|No| F{"Do the halves match directly or after dropping the middle digit?"}
    F -->|Yes| G["Return true"]
    F -->|No| B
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
- Half reversal avoids integer overflow.
- Reducing iterations by a constant factor does
  not change asymptotic complexity.
  
---

<a id="armstrong"></a>

### Problem 11 — Armstrong Number

[View Solution](../01-Mathematics/ArmstrongNumber.java)

#### Mathematical Definition

For a non-negative integer with d decimal digits $a_1,\ldots,a_d$, the Armstrong condition is

$$
n = \sum_{i=1}^{d} a_i^d
$$

| Input | Sum of powers | Armstrong? |
|---:|---|---|
| 0 | 0¹ = 0 | Yes |
| 5 | 5¹ = 5 | Yes |
| 153 | 1³ + 5³ + 3³ = 153 | Yes |
| 370 | 3³ + 7³ + 0³ = 370 | Yes |
| 371 | 3³ + 7³ + 1³ = 371 | Yes |
| 407 | 4³ + 0³ + 7³ = 407 | Yes |
| 1634 | 1⁴ + 6⁴ + 3⁴ + 4⁴ = 1634 | Yes |
| 9474 | 9⁴ + 4⁴ + 7⁴ + 4⁴ = 9474 | Yes |
| 123 | 1³ + 2³ + 3³ = 36 | No |

#### Dry Run

An Armstrong number equals the sum of each digit raised to the number of digits. For example, 1634 = 1⁴ + 6⁴ + 3⁴ + 4⁴.

| Digit processed | Power | Running sum |
|---|---:|---:|
| 4 | 256 | 256 |
| 3 | 81 | 337 |
| 6 | 1296 | 1633 |
| 1 | 1 | 1634 |

#### Mistake 18 — Using int for the accumulated sum

Each 9⁹ fits in an int, but the full sum for 999999999 is 3,486,784,401. Use a long accumulator. Once the sum exceeds n, no remaining term can reduce it.

| Expression | Value |
|---|---:|
| 9⁹ | 387,420,489 |
| 9 × 9⁹ | 3,486,784,401 |
| Integer.MAX_VALUE | 2,147,483,647 |

```java
long armstrongSum = 0L;
```

#### Mistake 19 — Returning long after multiplying in int

An int accumulator makes power(9, 10) return -808182895. The correct result is 3486784401. Returning long cannot repair arithmetic that already overflowed.

```mermaid
flowchart TD
    A["9⁹ = 387420489"] --> B{"Which type holds the next multiplication?"}
    B -->|int| C["Wraps to -808182895"]
    C --> D["Returning long preserves the wrong value"]
    B -->|long| E["9¹⁰ = 3486784401"]
```

Use `long result = 1L` inside the helper. A valid ten-digit input such as `1000000009` already requires calculating 9¹⁰.

```java
// Non-negative exponent, with the result in long range.
static long power(int base, int exponent) {
    long result = 1L;
    for (int i = 0; i < exponent; i++) {
        result *= base;
    }
    return result;
}
```

#### Mistake 20 — Casting a long result back to long

The helper already returns long. Math.pow returns double, and ^ means XOR in Java.

```java
sum += power(digit, digitCount);
```

#### Approach 1 — Math.pow()

`Math.pow` returns a `double`. For a Java `int` input, each digit power is at most 9¹⁰ and fits exactly in a `long`.

```java
static boolean isArmstrongMath(int n) {
    if (n < 0) return false;
    if (n < 10) return true;
    int digitCount = 0;
    for (int t = n; t > 0; t /= 10) digitCount++;

    long sum = 0L;
    for (int t = n; t > 0; t /= 10) {
        int digit = t % 10;
        sum += (long) Math.pow(digit, digitCount);
        if (sum > n) return false;
    }
    return sum == n;
}
```

#### Approach 2 — Repeated multiplication

```java
static boolean isArmstrongCustom(int n) {
    if (n < 0) return false;
    if (n < 10) return true;
    int digitCount = 0;
    for (int t = n; t > 0; t /= 10) digitCount++;

    long sum = 0L;
    for (int t = n; t > 0; t /= 10) {
        int digit = t % 10;
        sum += power(digit, digitCount);
        if (sum > n) return false;
    }
    return sum == n;
}
```

#### Early termination

For `199`, the first digit contributes 9³ = 729. I can return `false` immediately because every remaining contribution is non-negative. Equality alone is insufficient for early success because later digits could still increase the sum.

#### Cost of a complete traversal

| Digits | Calls | Multiplications per call | Total multiplications |
|---:|---:|---:|---:|
| 2 | 2 | 2 | 4 |
| 3 | 3 | 3 | 9 |
| 4 | 4 | 4 | 16 |
| 5 | 5 | 5 | 25 |
| 6 | 6 | 6 | 36 |
| 9 | 9 | 9 | 81 |

#### Approach 3 — Caching repeated powers

For d digits, calling a linear power helper d times costs O(d²). Computing at most ten distinct powers takes O(10d) time. Start a fresh cache when the exponent changes because 9⁴ and 9⁵ differ.

```java
static boolean isArmstrongCached(int n) {
    if (n < 0) return false;
    if (n < 10) return true;
    int d = 0;
    for (int t = n; t > 0; t /= 10) d++;
    long[] powers = new long[10];
    boolean[] known = new boolean[10];
    long sum = 0;
    for (int t = n; t > 0; t /= 10) {
        int digit = t % 10;
        if (!known[digit]) {
            powers[digit] = power(digit, d);
            known[digit] = true;
        }
        sum += powers[digit];
        if (sum > n) return false;
    }
    return sum == n;
}
```

---

#### Understanding the cache

Precomputation would fill all ten slots in advance. The method above uses memoization and fills a slot the first time a digit appears. For `9474`, the second 4 reuses 256. The boolean array distinguishes an unused slot from the valid value 0⁴ = 0.

| Digit | Fourth power |
|---:|---:|
| 0 | 0 |
| 1 | 1 |
| 2 | 16 |
| 3 | 81 |
| 4 | 256 |
| 5 | 625 |
| 6 | 1296 |
| 7 | 2401 |
| 8 | 4096 |
| 9 | 6561 |

The exponent is part of the calculation. A cache for four digits stores 9⁴ = 6561, while five digits require 9⁵ = 59049.

| Approach | Worst-case time | Auxiliary space |
|---|---|---|
| Math.pow with constant-cost calls | O(d) | O(1) |
| Repeated multiplication | O(d²) | O(1) |
| Memoized powers | O(d) | O(1) |

---

<a id="reverse-integer"></a>

### Problem 12 — Reverse Integer

[View Solution](../01-Mathematics/ReverseInteger.java) · [LeetCode 7](https://leetcode.com/problems/reverse-integer/)

#### Prevent overflow before appending a digit

Problem 09 allowed inputs up to one billion. This version accepts every signed int, forbids wider storage in the solution, and returns 0 if the reversed number falls outside the int range.

| Limit | Quotient on division by 10 | Remainder |
|---|---:|---:|
| 2147483647 | 214748364 | 7 |
| -2147483648 | -214748364 | -8 |

#### Why the limits end in 7 and −8

Java divides integers toward zero. If the current prefix is `214748364`, multiplying by ten leaves room for at most 7 more. At `-214748364`, the next signed digit can go down to −8. A larger positive prefix or smaller negative prefix already puts the result out of range.

```mermaid
flowchart TD
    A["Set reverseNum to zero"] --> B{"Any digits left?"}
    B -->|No| C["Return reverseNum"]
    B -->|Yes| D["Read the signed remainder"]
    D --> E{"Would appending it exceed either limit?"}
    E -->|Yes| F["Return zero"]
    E -->|No| G["Append the digit and divide x by ten"]
    G --> B
```

#### Java solution

```java
public static int reverse(int x) {
    int reverseNum = 0;
    while (x != 0) {
        int lastDigit = x % 10;

        // Check the limits before multiplying or adding.
        if (reverseNum > Integer.MAX_VALUE / 10 ||
                (reverseNum == Integer.MAX_VALUE / 10 && lastDigit > 7)) {
            return 0;
        }
        if (reverseNum < Integer.MIN_VALUE / 10 ||
                (reverseNum == Integer.MIN_VALUE / 10 && lastDigit < -8)) {
            return 0;
        }

        reverseNum = reverseNum * 10 + lastDigit;
        x /= 10;
    }
    return reverseNum;
}
```

#### Dry run with a negative input

| x before division | Signed digit | New reverseNum | Remaining x |
|---:|---:|---:|---:|
| -120 | 0 | 0 | -12 |
| -12 | -2 | -2 | -1 |
| -1 | -1 | -21 | 0 |

#### Overflow example

For 1534236469, the first nine extracted digits build 964632435. The next digit is 1. Since the prefix already exceeds 214748364, return 0 before multiplication.

The signed remainder preserves the sign without calling `Math.abs`, even for `Integer.MIN_VALUE`.

The exact-boundary checks describe a general signed decimal append. For a real 32-bit input, a tenth extracted digit can only have magnitude 1 or 2. This makes the equality checks defensive here.

| Input | Expected output |
|---:|---:|
| 0 | 0 |
| -120 | -21 |
| 1534236469 | 0 |
| 2147483647 | 0 |
| 1463847412 | 2147483641 |
| -1463847412 | -2147483641 |
| 1563847412 | 0 |
| -1563847412 | 0 |
| -2147483648 | 0 |

One iteration removes one digit. For d digits the worst-case time is O(d) and auxiliary space is O(1).

---

<a id="print-divisors"></a>

### Problem 13 — Print All Divisors

[View solution](../01-Mathematics/PrintDivisors.java)

#### Mistake 21 — Storing divisors before printing

I allocated `new int[n]` and then used a second loop to print the stored values. For n = 1,000,000, that array has a million slots for just 49 divisors. Printing each divisor as I find it reduces auxiliary space from O(n) to O(1).

#### Mistake 22 — Printing each divisor on a new line

I used `println` inside the loop. Now I use `System.out.print(i + " ")` for each divisor and call `System.out.println()` once in `main` after each input.

#### Four approaches

| Approach | Time | Auxiliary space | Ascending order |
|---|---|---|---|
| Scan 1 through n | O(n) | O(1) | Yes |
| Scan through n / 2 and print n | O(n) | O(1) | Yes |
| Print both factors together | O(√n) | O(1) | No guarantee |
| Print small factors forward and partners backward | O(√n) | O(1) | Yes |

Every pair has a factor at most √n. Otherwise the product would exceed n. In the first pass, `(long) i * i <= n` includes the square root and widens the multiplication before it happens.

For 36, the first pass prints `1 2 3 4 6`. The backward pass starts at 6.

| Candidate | Partner | Action |
|---:|---:|---|
| 6 | 6 | Already printed |
| 5 | — | Skip because 36 % 5 is nonzero |
| 4 | 9 | Print 9 |
| 3 | 12 | Print 12 |
| 2 | 18 | Print 18 |
| 1 | 36 | Print 36 |

```java
for (int i = (int) Math.sqrt(n); i >= 1; i--) {
    if (n % i == 0 && i != n / i) {
        System.out.print((n / i) + " ");
    }
}
```

The quotient increases as the divisor decreases. The equality check skips the repeated square root, including when n = 1. Both passes together check 2⌊√n⌋ candidates.

---

## 4. Recursion

### Learning — Importance of a Base Case

Every terminating recursive solution requires:

- A valid base case.
- Progress towards the base case.

### Incorrect Approach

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

### Correct Approach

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
| Integer power | exponent == 0 | 1 |

A base case should preserve the mathematical
meaning of the operation.

### Recursive vs Iterative Approaches

| Property | Iteration | Recursion |
|---|---|---|
| Repetition | Loop | Method calls |
| Termination | Loop condition | Base case |
| Stack space for d digits | O(1) | O(d) |
| Risk if progress stops | Infinite loop | Stack overflow |

### Recursion Checklist

- Identify the smallest valid input.
- Define the base case.
- Break the problem into smaller subproblems.
- Ensure every call progresses towards termination.
- Understand how return values are combined.
- Analyze recursion depth and stack memory.

---

## 5. Java Specific Mistakes

### Mistake 08 — Assuming multiplication supports short-circuit evaluation

```java
return (n % 10) * productOfDigits(n / 10);
```

Even if the first operand is zero, Java still
evaluates the recursive method call.

### Example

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

### Learning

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

### Example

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

### Learning

- Read constraints carefully.
- Calculate the maximum possible result.
- Check intermediate calculations.
- Choose the appropriate data type.
- Justify overflow analysis mathematically.

---

### Mistake 10 — Assuming automatic integer promotion during overflow

### Incorrect Approach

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

### Correct Approach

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

### Learning

Promote at least one operand to long before
multiplication when the result could exceed int limits.

---

### Casting Order

| Expression | When multiplication happens |
|---|---|
| `(long) (a * b)` | Before widening, so the int can overflow |
| `(long) a * b` | After widening the first operand |
| `1L * a * b` | In long arithmetic from the first operation |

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

### Comparison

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

### Safe Approach

```java
long number = Math.abs((long) n);
```

### Math.pow() and XOR

| Expression | Result |
|---|---|
| `5 ^ 3` | 6, because Java applies bitwise XOR |
| `Math.pow(5, 3)` | 125.0 as a double |
| `5 * 5 * 5` | 125 as an int |

Assigning `Math.pow(2, 3)` directly to an `int` fails to compile. An explicit cast such as `(int) Math.pow(2, 3)` works for this example. Check the range and precision before converting larger results.

### Java Integer Limits

| Data Type | Size | Minimum | Maximum |
|-----------|------|--------:|--------:|
| byte | 8 bits | -128 | 127 |
| short | 16 bits | -32768 | 32767 |
| int | 32 bits | -2147483648 | 2147483647 |
| long | 64 bits | -9223372036854775808 | 9223372036854775807 |

---

### Useful Java Constants

Use `Integer.MIN_VALUE` and `Integer.MAX_VALUE` for signed 32-bit bounds. The wrapper classes `Byte`, `Short` and `Long` also provide `MIN_VALUE` and `MAX_VALUE`.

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
| Calculate an Armstrong sum | `sum += power(digit, digitCount)` |
| Compare a full reversal | `original == reversed` |
| Compare even halves | `x == reversedHalf` |
| Drop the middle digit | `x == reversedHalf / 10` |
| Check signed append limits | Compare with `Integer.MAX_VALUE / 10` and `Integer.MIN_VALUE / 10` before appending |

### Variable Initialization

| Operation | Initial Value |
|-----------|---------------|
| Sum | 0 |
| Product | 1 |
| Counter | 0 |
| Reversed number | 0 |
| Largest decimal digit | 0 |
| Smallest decimal digit | 9 |
| Maximum integer search | Integer.MIN_VALUE |
| Minimum integer search | Integer.MAX_VALUE |
| Frequency array | new int[10] |
| Reversed half | 0 |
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
| Reverse half the digits | while (x > reversedHalf) |
| Repeat a known number of times | for loop |

### Important Optimization Techniques

| Technique | Example |
|---|---|
| Early termination | Return zero after finding a zero in a digit product |
| Loop fusion | Compute sum and product in one pass |
| Direct addressing | Use a digit as a frequency array index |
| Half reversal | Compare the two halves of a palindrome |
| Precomputation | Fill a table of all ten digit powers in advance |
| Memoization | Compute and store only the powers needed |
| Mathematical identity | Start a product at one |
| Constraint analysis | Check overflow before appending a signed digit |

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
| Palindrome — full or half reversal | O(log n) | O(1) |
| Armstrong — Math.pow with constant-cost library calls | O(log n) | O(1) |
| Armstrong — repeated multiplication | O((log n)²) | O(1) |
| Armstrong — cached powers | O(log n) | O(1) |
| Reverse Integer | O(d) | O(1) |
| Print All Divisors — sorted pairs | O(√n) | O(1) |

These are worst-case costs. For signed reversal, d counts decimal digits without the sign. Zero has one digit. For positive n, d = ⌊log₁₀ n⌋ + 1.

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

- Test helper methods independently.
- Check the type of each intermediate calculation.
- Explain when an early return is safe.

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
| isArmstrong2 | isArmstrongCustom |
| isPalindrome2 | isPalindromeOptimized |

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

Before submitting any solution, ask yourself:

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

### Optimization

- [ ] Can I reduce unnecessary operations?
- [ ] Can I solve the problem in a single traversal?
- [ ] Can I apply early termination?
- [ ] Can I reduce auxiliary memory usage?

### Testing

- [ ] Have I tested the minimum allowed input?
- [ ] Have I tested the maximum allowed input?
- [ ] Have I tested zero where applicable?
- [ ] Have I tested negative numbers where applicable?
- [ ] Have I tested repeated values?
- [ ] Have I tested special cases?
- [ ] Have I performed a manual dry run?

- [ ] Have I tested the helper methods on their own?
- [ ] Have I checked both integer bounds before any operation that might overflow?
- [ ] Have I tested a valid result close to each limit?

### Complexity Analysis

- [ ] Have I analyzed time complexity?
- [ ] Have I analyzed auxiliary space complexity?
- [ ] Have I considered recursive call stack memory?
- [ ] Can I justify my complexity analysis?

### Interview Preparation

- [ ] Can I explain my approach in simple English?
- [ ] Can I explain why my solution works?
- [ ] Can I discuss alternative approaches?
- [ ] Can I explain the trade-offs?
- [ ] Can I answer follow-up questions?

### GitHub Documentation

- [ ] Have I documented the solution?
- [ ] Have I used meaningful variable names?
- [ ] Have I removed unnecessary comments?
- [ ] Have I updated PROGRESS.md?
- [ ] Have I documented new mistakes?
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
- Practice explaining solutions in simple language.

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
| 15 | Treating positive numbers ending in zero as palindromes | Reject them and preserve zero |
| 16 | Assuming the reversed number fits in int | Use long when allowed or reverse half |
| 17 | Assuming full reversal is necessary | Compare the two halves |
| 18 | Storing the Armstrong sum in int | Use a long accumulator |
| 19 | Multiplying in int inside a long helper | Widen before multiplying |
| 20 | Casting an existing long to long | Check the helper signature |
| 21 | Allocating an array just to print divisors | Print directly |
| 22 | Calling println for every divisor | Print one newline per input |

---

## Solution Index

| # | Problem | Difficulty | Solution |
|---|---|---|---|
| 01 | Count Digits | 🟢 Easy | [Java](../01-Mathematics/CountDigits.java) |
| 02 | Sum of Digits | 🟢 Easy | [Java](../01-Mathematics/SumOfDigits.java) |
| 03 | Product of Digits | 🟢 Easy | [Java](../01-Mathematics/ProductOfDigits.java) |
| 04 | Subtract Product and Sum (LC 1281) | 🟢 Easy | [Java](../01-Mathematics/SubtractProductAndSum.java) |
| 05 | Count Even and Odd Digits | 🟢 Easy | [Java](../01-Mathematics/CountEvenOddDigits.java) |
| 06 | Largest and Smallest Digit | 🟢 Easy | [Java](../01-Mathematics/LargestSmallestDigit.java) |
| 07 | Frequency of a Digit | 🟢 Easy | [Java](../01-Mathematics/DigitFrequency.java) |
| 08 | Frequency of All Digits | 🟢 Easy | [Java](../01-Mathematics/DigitFrequency.java) |
| 09 | Reverse a Number | 🟢 Easy | [Java](../01-Mathematics/ReverseNumber.java) |
| 10 | Palindrome Number (LC 9) | 🟢 Easy | [Java](../01-Mathematics/PalindromeNumber.java) |
| 11 | Armstrong Number | 🟢 Easy | [Java](../01-Mathematics/ArmstrongNumber.java) |
| 12 | Reverse Integer (LC 7) | 🟡 Medium | [Java](../01-Mathematics/ReverseInteger.java) |
| 13 | Print All Divisors | 🟢 Easy | [Java](../01-Mathematics/PrintDivisors.java) |

---

[Back to Repository](../README.md) | [View Progress](../PROGRESS.md)