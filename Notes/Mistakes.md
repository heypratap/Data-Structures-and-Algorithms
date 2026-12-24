# DSA — Mistakes and Learnings

A collection of mistakes I made while solving DSA problems,
their corrections, alternative approaches and important
concepts to remember during interview preparation.

- Language: Java
- Started: 14 December 2026
- Last Updated: 22 December 2026
- Problems Solved: 9
- Mistakes Documented: 14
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

---

## 1. Time Complexity

### Mistake 01 — Assuming every single loop runs N times

Initially, I assumed that a single loop always has O(n)
time complexity.

```java
for (int i = 1; i <= n; i *= 2) {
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

## 3. Mathematics and Digit Manipulation

### Problem 01 — Count Digits

[View Solution](../01-Mathematics/CountDigits.java)

### Important Edge Case

Input: 0

Expected Output: 1

A standard while loop with the condition `n > 0`
will never execute when n is zero.

### Approach 1 — Explicit Condition

```java
if (n == 0) {
    return 1;
}
```

### Approach 2 — Do-While Loop

```java
int count = 0;

do {
    count++;
    n /= 10;
} while (n > 0);
```

### Approach 3 — Mathematical Formula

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

### Learning

- Zero is a single-digit number.
- A do-while loop executes at least once.
- Integer division by 10 removes the last digit.
- Logarithmic formulas require special handling for zero.
- Floating-point calculations may introduce precision limitations.

### Complexity

| Approach | Time | Space |
|----------|------|-------|
| While Loop | O(log n) | O(1) |
| Do-While Loop | O(log n) | O(1) |
| Math.log10 with fixed-width inputs | O(1) | O(1) |

---

### Problem 02 — Sum of Digits

[View Solution](../01-Mathematics/SumOfDigits.java)

### Mistake 04 — Redundant condition

```java
int sum = 0;

if (n == 0) {
    return 0;
}
```

### Correction

```java
int sum = 0;

while (n > 0) {
    sum += n % 10;
    n /= 10;
}

return sum;
```

The initial value of sum already handles zero.

### Recursive Approach

```java
public static int sumOfDigits(int n) {

    if (n == 0) {
        return 0;
    }

    return (n % 10) + sumOfDigits(n / 10);
}
```

### Learning

- Avoid unnecessary conditions.
- Initialize the sum with zero.
- Zero is the additive identity.
- Recursive solutions require a valid base case.

$$
x + 0 = x
$$

### Complexity

| Approach | Time | Auxiliary Space |
|----------|------|-----------------|
| Iterative | O(log n) | O(1) |
| Recursive | O(log n) | O(log n) |

---

### Problem 03 — Product of Digits

[View Solution](../01-Mathematics/ProductOfDigits.java)

### Mistake 05 — Overlapping conditions

```java
if (n == 0) {
    return 0;
}

if (n < 10) {
    return n;
}
```

### Correction

```java
if (n < 10) {
    return n;
}
```

The second condition already handles zero for
non-negative inputs.

### Learning

Always check whether an existing condition covers
another condition.

---

### Mistake 06 — Missing early termination

Once a zero digit is encountered, the final product
will always be zero.

### Optimization

```java
int digit = n % 10;

if (digit == 0) {
    return 0;
}
```

### Example

Input: 987654302

| Approach | Iterations |
|----------|------------|
| Original | 9 |
| Optimized | 2 |

### Learning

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

### Recursive Base Case

```java
if (n < 10) {
    return n;
}
```

Returning zero after removing every digit would
incorrectly make every product zero.

### Complexity

| Approach | Best Time | Worst Time | Auxiliary Space |
|----------|-----------|------------|-----------------|
| Iterative | O(1) | O(log n) | O(1) |
| Recursive | O(1) | O(log n) | O(log n) |

---

### Problem 04 — Subtract the Product and Sum of Digits

[View Solution](../01-Mathematics/SubtractProductAndSum.java)

[LeetCode 1281](https://leetcode.com/problems/subtract-the-product-and-sum-of-digits-of-an-integer/)

### Learning — Single Traversal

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

### Important Observation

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

### Learning

- Combine independent calculations in a single traversal.
- Avoid repeated digit extraction.
- Combining compatible loops is called loop fusion.
- Apply early termination only when the remaining input
  cannot change the final result.

### Complexity

| Time Complexity | Space Complexity |
|-----------------|------------------|
| O(log n) | O(1) |

---

### Problem 05 — Count Even and Odd Digits

[View Solution](../01-Mathematics/CountEvenOddDigits.java)

### Important Edge Case

Input: 0

Expected Output: [1, 0]

Zero is an even digit.

### Approach 1 — Modulo Operator

```java
if (digit % 2 == 0) {
    evenCount++;
} else {
    oddCount++;
}
```

### Approach 2 — Bitwise AND

```java
if ((digit & 1) == 0) {
    evenCount++;
} else {
    oddCount++;
}
```

### Understanding Binary Parity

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

### Learning

- Every even integer has a least significant bit of 0.
- Every odd integer has a least significant bit of 1.
- Both approaches require O(1) time per digit.
- Returning an array of size two requires constant space.
- A do-while loop can handle the zero edge case automatically.

### Complexity

| Time Complexity | Space Complexity |
|-----------------|------------------|
| O(log n) | O(1) |

---

### Problem 06 — Largest and Smallest Digit

[View Solution](../01-Mathematics/LargestSmallestDigit.java)

### Correct Initialization

```java
int largest = 0;
int smallest = 9;
```

Decimal digits always lie between 0 and 9.

### Incorrect Initialization

```java
int largest = 0;
int smallest = 0;
```

The smallest value would remain zero even when
the input does not contain zero.

### Example

```text
Input: 5832

Incorrect Output: [8, 0]
Correct Output: [8, 2]
```

### Mistake 07 — Missing early termination opportunity

Initially, I considered only the zero input when
thinking about early termination.

### Correction

```java
if (largest == 9 && smallest == 0) {
    break;
}
```

Once both extreme values are found, no remaining
digit can change the result.

### Example

Input: 876543209

| Approach | Iterations |
|----------|------------|
| Original | 9 |
| Optimized | 2 |

### Learning

- Understand the possible range of input values.
- Initialize minimum and maximum variables carefully.
- Use independent comparisons when both values may
  need updating during the same iteration.
- Stop processing when the best possible result is guaranteed.

### Alternative Initialization for Arrays

```java
int largest = Integer.MIN_VALUE;
int smallest = Integer.MAX_VALUE;
```

For a non-empty array:

```java
int largest = arr[0];
int smallest = arr[0];
```

### Complexity

| Best Case | Worst Case | Space |
|-----------|------------|-------|
| O(1) | O(log n) | O(1) |

---

### Problem 07 — Frequency of a Digit

[View Solution](../01-Mathematics/DigitFrequency.java)

### Mistake 11 — Confusing edge cases with early termination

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

### Correct Approach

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

### Learning

- Searching for existence can stop after the first match.
- Counting occurrences generally requires a complete traversal.
- Edge case handling and early termination serve different purposes.

### Comparison

| Problem | Early Termination |
|---------|-------------------|
| Product of Digits | When a zero digit is found |
| Largest and Smallest Digit | When both 0 and 9 are found |
| Frequency of a Digit | Generally requires complete traversal |
| Check if a Digit Exists | When the first match is found |

---

### Mistake 12 — Confusion about fixed-size array complexity

Initially, I considered an array of size 10 to have
O(n) or O(10) space complexity.

```java
int[] frequency = new int[10];
```

### Correction

The size of the array remains constant regardless of
the number of digits in the input.

Therefore:

$$
O(10) = O(1)
$$

### Learning

- Fixed-size arrays require constant space.
- Consider whether the array size depends on input size.
- Constant memory usage can still involve multiple variables.

---

### Problem 08 — Frequency of All Digits

[View Solution](../01-Mathematics/DigitFrequency.java)

### Mistake 13 — Redundant zero check inside a do-while loop

While implementing digit frequency counting, I added
an explicit condition inside a do-while loop.

```java
if (n == 0 && d == 0) {
    return 1;
}
```

### Correction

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

### Learning — Direct Addressing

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

### Dry Run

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

### Why is this safe?

- Every decimal digit belongs to the range 0 to 9.
- An array of length 10 has valid indices from 0 to 9.
- Every extracted digit is a valid index for non-negative inputs.

### Frequency Array Patterns

| Data | Array Size | Index Expression |
|------|------------|------------------|
| Decimal digits | 10 | digit |
| Lowercase English letters | 26 | ch - 'a' |
| Uppercase English letters | 26 | ch - 'A' |
| ASCII characters | 128 | ch |
| Integers from 0 to 100 | 101 | num |

### Complexity

| Operation | Complexity |
|-----------|------------|
| Building frequency array | O(log n) |
| Updating frequency | O(1) |
| Accessing frequency | O(1) |
| Auxiliary space | O(1) |

### Future Applications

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

### Mistake 14 — Assuming Math.abs() alone handles negative numbers

Initially, I suggested converting negative numbers
to positive numbers using Math.abs() before reversal.

### Problem

- The original sign must be preserved.
- Math.abs(Integer.MIN_VALUE) cannot produce a positive int.
- An additional sign restoration step would be required.

### Alternative Approach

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

### Dry Run — Positive Number

Input: 12345

| Input | Digit | Calculation | Reversed Number |
|-------|-------|-------------|-----------------|
| 12345 | 5 | 0 × 10 + 5 | 5 |
| 1234 | 4 | 5 × 10 + 4 | 54 |
| 123 | 3 | 54 × 10 + 3 | 543 |
| 12 | 2 | 543 × 10 + 2 | 5432 |
| 1 | 1 | 5432 × 10 + 1 | 54321 |

### Dry Run — Negative Number

Input: -1234

| Input | Digit | Reversed Number |
|-------|-------|-----------------|
| -1234 | -4 | -4 |
| -123 | -3 | -43 |
| -12 | -2 | -432 |
| -1 | -1 | -4321 |

### Learning — Number Reconstruction

```java
reversedNumber = reversedNumber * 10 + digit;
```

- Multiplying by 10 shifts decimal digits to the left.
- Adding a digit places it in the units position.
- Trailing zeros disappear naturally during reversal.
- Java integer division truncates towards zero.
- A non-zero remainder follows the dividend's sign.
- Using `n != 0` allows traversal of negative numbers.

### Handling Trailing Zeros

```text
Input: 1200

Step 1: 0 × 10 + 0 = 0
Step 2: 0 × 10 + 0 = 0
Step 3: 0 × 10 + 2 = 2
Step 4: 2 × 10 + 1 = 21

Output: 21
```

### Learning — Integer Overflow Analysis

For inputs between 0 and 1,000,000,000:

| Property | Value |
|----------|------:|
| Maximum possible reversed number | 999999999 |
| Integer.MAX_VALUE | 2147483647 |

Integer overflow cannot occur under these constraints.

For unrestricted 32-bit integer inputs, the reversed
number may exceed the integer range and requires
explicit overflow handling.

### Complexity

| Type | Complexity |
|------|------------|
| Time | O(log n) for positive n |
| Auxiliary Space | O(1) |

---

### Problem 10 — Palindrome Number

[View Solution](../01-Mathematics/PalindromeNumber.java)

[LeetCode 9](https://leetcode.com/problems/palindrome-number/)

### Mistake 15 — Assuming positive numbers ending in zero can be palindromes

Initially, I assumed that a positive integer ending
in zero could be a palindrome.

### Correction

A positive integer ending in zero would need to
start with zero to be a palindrome.

Leading zeros have no effect on an integer's value.

| Input | Reversed | Palindrome |
|-------|----------|------------|
| 10 | 1 | False |
| 120 | 21 | False |
| 1000 | 1 | False |
| 0 | 0 | True |

### Early Termination

```java
if (x < 0 || (x % 10 == 0 && x != 0)) {
    return false;
}
```

---

### Mistake 16 — Assuming integer reversal cannot overflow

The previous reverse-number problem had a maximum
input of 1,000,000,000.

This problem accepts the complete signed 32-bit
integer range.

### Example

```text
Input: 2147483647

Mathematical Reverse: 7463847412

Integer.MAX_VALUE: 2147483647
```

The reversed value exceeds the maximum integer limit.

### Correction

```java
long reversedNum = 0;
```

### Learning

- Always recheck problem constraints.
- Intermediate calculations can overflow.
- Never assume that a reversed integer fits within
  the original data type.

---

### Mistake 17 — Assuming complete reversal is necessary

Initially, I assumed that detecting a palindrome
requires reversing the complete number.

### Optimized Approach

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

### Even-Length Palindrome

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

### Odd-Length Palindrome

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

### Complexity Comparison

| Approach | Time | Space |
|----------|------|-------|
| Full Reversal | O(log n) | O(1) |
| Half Reversal | O(log n) | O(1) |

### Learning

- Full traversal is not always necessary.
- Mathematical properties can simplify algorithms.
- Half reversal avoids integer overflow.
- Reducing iterations by a constant factor does
  not change asymptotic complexity.
  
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

A base case should preserve the mathematical
meaning of the operation.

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

### Java Integer Limits

| Data Type | Size | Minimum | Maximum |
|-----------|------|--------:|--------:|
| byte | 8 bits | -128 | 127 |
| short | 16 bits | -32768 | 32767 |
| int | 32 bits | -2147483648 | 2147483647 |
| long | 64 bits | -9223372036854775808 | 9223372036854775807 |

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

The table describes worst-case complexity for positive n.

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

---

## Solution Index

| # | Problem | Solution |
|---|---------|----------|
| 01 | Count Digits | [Java](../01-Mathematics/CountDigits.java) |
| 02 | Sum of Digits | [Java](../01-Mathematics/SumOfDigits.java) |
| 03 | Product of Digits | [Java](../01-Mathematics/ProductOfDigits.java) |
| 04 | Subtract Product and Sum | [Java](../01-Mathematics/SubtractProductAndSum.java) |
| 05 | Count Even and Odd Digits | [Java](../01-Mathematics/CountEvenOddDigits.java) |
| 06 | Largest and Smallest Digit | [Java](../01-Mathematics/LargestSmallestDigit.java) |
| 07 | Frequency of a Digit | [Java](../01-Mathematics/DigitFrequency.java) |
| 08 | Frequency of All Digits | [Java](../01-Mathematics/DigitFrequency.java) |
| 09 | Reverse a Number | [Java](../01-Mathematics/ReverseNumber.java) |

---

[Back to Repository](../README.md) | [View Progress](../PROGRESS.md)