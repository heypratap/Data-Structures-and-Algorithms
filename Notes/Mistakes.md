# DSA — Mistakes and Learnings

A collection of mistakes I made while solving DSA problems,
their corrections and important concepts to remember.

- Language: Java
- Started: 14 December 2026
- Last Updated: 21 December 2026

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
```

Maximum active calls = 5

| Approach | Time Complexity | Auxiliary Space |
|----------|-----------------|-----------------|
| Iterative | O(log n) | O(1) |
| Recursive | O(log n) | O(log n) |

### Learning

Always include maximum recursive call stack depth
when calculating auxiliary space complexity.

---

### Learning — Fixed-size arrays

```java
int[] arr = new int[2];
```

This requires O(1) space because the array size
does not depend on the input.

| Declaration | Space Complexity |
|-------------|------------------|
| int[2] | O(1) |
| int[10] | O(1) |
| int[100] | O(1) |
| int[n] | O(n) |
| int[n][n] | O(n²) |

---

## 3. Mathematics and Digit Manipulation

### Problem 01 — Count Digits

[View Solution](../01-Mathematics/CountDigits.java)

### Important Edge Case

Input: 0

Expected Output: 1

A standard while loop with the condition `n > 0`
will never execute when n is zero.

### Approach 1 — Explicit condition

```java
if (n == 0) {
    return 1;
}
```

### Approach 2 — Do-while loop

```java
int count = 0;

do {
    count++;
    n /= 10;
} while (n > 0);
```

### Learning

- Zero is a single-digit number.
- A do-while loop executes at least once.
- Integer division by 10 removes the last digit.

### Mathematical Formula

For positive integers:

$$
Digits = \lfloor \log_{10}(n) \rfloor + 1
$$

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

### Learning

- Avoid unnecessary conditions.
- Initialize the sum with zero.
- Zero is the additive identity.

$$
x + 0 = x
$$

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

---
---

### Problem 07 — Frequency of a Digit

[View Solution](../01-Mathematics/DigitFrequency.java)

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
int[] frequency = new int[10];

do {
    int digit = n % 10;
    frequency[digit]++;
    n /= 10;
} while (n > 0);
```

### Why is this safe?

- Every decimal digit belongs to the range 0 to 9.
- An array of length 10 has valid indices from 0 to 9.
- Every extracted digit is a valid index for non-negative inputs.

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

### Learning

- Searching for existence can stop after the first match.
- Counting occurrences generally requires a complete traversal.
- Edge case handling and early termination serve different purposes.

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

Therefore, O(10) simplifies to O(1).

| Array | Space Complexity |
|-------|------------------|
| int[10] | O(1) |
| int[26] | O(1) |
| int[256] | O(1) |
| int[n] | O(n) |
| int[n][n] | O(n²) |

### Learning — Frequency Arrays

A frequency array stores the occurrence count of each
value using that value as an index.

```java
int[] frequency = new int[10];

int digit = n % 10;

frequency[digit]++;
```

- Decimal digits have a fixed range from 0 to 9.
- Integer arrays are initialized with zero by default.
- Updating a frequency takes O(1) time.
- Accessing a frequency takes O(1) time.
- A frequency array of size 10 requires O(1) space.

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

Result = -6
```

The remaining digits are still required to calculate the sum.

### Learning

- Combine independent calculations in a single traversal.
- Avoid repeated digit extraction.
- Apply early termination only when the remaining input
  cannot change the final result.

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

### Learning

- Every even integer has a least significant bit of 0.
- Every odd integer has a least significant bit of 1.
- Both approaches require O(1) time per digit.
- Returning an array of size two requires constant space.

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

### Learning

- Understand the possible range of input values.
- Initialize minimum and maximum variables carefully.
- Use independent comparisons when both values may
  need updating during the same iteration.

---

## 4. Recursion

### Learning — Importance of a base case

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

### Learning — Choosing the correct base case

| Problem | Base Case | Return Value |
|---------|-----------|--------------|
| Sum of Digits | n == 0 | 0 |
| Product of Digits | n < 10 | n |
| Factorial | n == 0 | 1 |

A base case should preserve the mathematical
meaning of the operation.

---

## 5. Java Specific Mistakes

### Mistake 08 — Assuming multiplication supports short-circuit evaluation

```java
return (n % 10) * productOfDigits(n / 10);
```

Even if the first operand is zero, Java still
evaluates the recursive method call.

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

| Data Type | Minimum | Maximum |
|-----------|--------:|--------:|
| byte | -128 | 127 |
| short | -32768 | 32767 |
| int | -2147483648 | 2147483647 |
| long | -9223372036854775808 | 9223372036854775807 |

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

### Variable Initialization

| Operation | Initial Value |
|-----------|---------------|
| Sum | 0 |
| Product | 1 |
| Counter | 0 |
| Largest decimal digit | 0 |
| Smallest decimal digit | 9 |
| Maximum integer search | Integer.MIN_VALUE |
| Minimum integer search | Integer.MAX_VALUE |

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

### Naming Improvements

| Avoid | Prefer |
|-------|--------|
| numberOfDigit | digitCount |
| countDigits2 | countDigitsDoWhile |
| sumOfDigits2 | sumOfDigitsRecursive |
| productOfDigits2 | productOfDigitsRecursive |
| temp1 | largest |
| temp2 | smallest |

---

## 8. Problem-Solving Checklist

Before submitting any solution, ask yourself:

- [ ] Have I understood the problem statement?
- [ ] Have I checked the input constraints?
- [ ] Have I identified the edge cases?
- [ ] Have I considered integer overflow?
- [ ] Have I initialized variables correctly?
- [ ] Can I reduce unnecessary operations?
- [ ] Can I solve the problem in a single traversal?
- [ ] Can I apply early termination?
- [ ] Have I tested the solution with different inputs?
- [ ] Have I analyzed time complexity?
- [ ] Have I analyzed auxiliary space complexity?
- [ ] Have I considered recursive call stack memory?
- [ ] Can I explain my approach in an interview?
- [ ] Have I documented the solution?

---

## 9. Key Takeaways

- Correctness comes before optimization.
- Understand the constraints before selecting an approach.
- Always consider edge cases.
- Understand why an algorithm works.
- Analyze the growth of time and space requirements.
- Learn from mistakes and avoid repeating them.
- Practice explaining solutions in simple language.