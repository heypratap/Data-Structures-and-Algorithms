# DSA Progress Tracker

- Language: Java
- Started: 14 December 2026
- Target: 450 Problems
- Goal: SDE-1 Interview Preparation
- Current Topic: Mathematics

**30 December 2026** · 14/450 solved (3.11%) · 436 remaining

## 1. Overall Statistics

| Difficulty | Target | Solved |
|---|---:|---:|
| Easy | 150 | 13 |
| Medium | 220 | 1 |
| Hard | 80 | 0 |
| Total | 450 | 14 |

## 2. Topic-wise Progress

| Topic | Solved | Status |
|---|---:|---|
| Time & Space Complexity | — | ✅ Completed |
| Mathematics | 14 | 🟡 In Progress |
| Patterns | 0 | ⬜ Pending |
| Recursion | 0 | ⬜ Pending |
| Bit Manipulation | 0 | ⬜ Pending |
| Arrays | 0 | ⬜ Pending |
| Strings | 0 | ⬜ Pending |
| Hashing | 0 | ⬜ Pending |
| Searching | 0 | ⬜ Pending |
| Sorting | 0 | ⬜ Pending |
| Two Pointers | 0 | ⬜ Pending |
| Sliding Window | 0 | ⬜ Pending |
| Prefix Sum | 0 | ⬜ Pending |
| Intervals | 0 | ⬜ Pending |
| Linked List | 0 | ⬜ Pending |
| Stack | 0 | ⬜ Pending |
| Queue | 0 | ⬜ Pending |
| Backtracking | 0 | ⬜ Pending |
| Binary Trees | 0 | ⬜ Pending |
| Binary Search Trees | 0 | ⬜ Pending |
| Heap | 0 | ⬜ Pending |
| Greedy | 0 | ⬜ Pending |
| Graphs | 0 | ⬜ Pending |
| Dynamic Programming | 0 | ⬜ Pending |
| Trie | 0 | ⬜ Pending |
| Advanced DSA | 0 | ⬜ Pending |

## 3. Daily Learning Log

### December 2026

| Date | Topic | What I Learned |
|---|---|---|
| 14 Dec | Foundations | Time and space complexity |
| 17 Dec | Mathematics | Extracting, removing and appending digits |
| 18 Dec | Mathematics | Counting digits with while and do-while loops |
| 18 Dec | Recursion | Iterative and recursive sums, base cases and stack unwinding |
| 20 Dec | Mathematics | Digit products, multiplicative identity and early termination |
| 20 Dec | Optimization | Loop fusion in LeetCode 1281 |
| 20 Dec | Bit manipulation | Counting even and odd digits with remainder or bitwise AND |
| 21 Dec | Mathematics | Minimum and maximum initialization and early termination |
| 21 Dec | Arrays | Counting one digit and all digits using direct addressing |
| 21 Dec | Space complexity | Fixed-size arrays and constant-time frequency lookup |
| 22 Dec | Mathematics | Reversing numbers, handling trailing zeros and signed remainders |
| 22 Dec | Java | Checking integer limits against input constraints |
| 24 Dec | Mathematics | Full and half reversal for even- and odd-length palindromes |
| 24 Dec | Java | Avoiding overflow when reversing an int |
| 25 Dec | Mathematics | Armstrong numbers, Math.pow(), casting and custom powers |
| 25 Dec | Optimization | Early exit for non-negative sums, precomputation and memoization |
| 25 Dec | Complexity | Counting helper calls inside loops and checking intermediate arithmetic |
| 26 Dec | Mathematics | Reversed a signed integer using int only and checked both limits before appending each digit |
| 28 Dec | Mathematics | Printed divisors in one pass and by factor pairs. Used a backward pass to print larger factors in order and skipped duplicate square roots. |
| 30 Dec | Mathematics | Counted divisors with brute force and square-root pairs. Counted a perfect square's root only once. |

## 4. Problem Solving Tracker

| # | Date | Problem | Difficulty | Approach | Status |
|---|---|---|---|---|---|
| 01 | 18 Dec 2026 | [Count Digits](./01-Mathematics/CountDigits.java) | Easy | While and do-while | 🟢 |
| 02 | 18 Dec 2026 | [Sum of Digits](./01-Mathematics/SumOfDigits.java) | Easy | Iteration and recursion | 🟢 |
| 03 | 20 Dec 2026 | [Product of Digits](./01-Mathematics/ProductOfDigits.java) | Easy | Iteration and recursion | 🟢 |
| 04 | 20 Dec 2026 | [Subtract Product and Sum (LC 1281)](./01-Mathematics/SubtractProductAndSum.java) | Easy | Single traversal | 🟢 |
| 05 | 20 Dec 2026 | [Count Even and Odd Digits](./01-Mathematics/CountEvenOddDigits.java) | Easy | Digit parity | 🟢 |
| 06 | 21 Dec 2026 | [Largest and Smallest Digit](./01-Mathematics/LargestSmallestDigit.java) | Easy | Min-max tracking | 🟢 |
| 07 | 21 Dec 2026 | [Frequency of a Digit](./01-Mathematics/DigitFrequency.java) | Easy | Counting matches | 🟢 |
| 08 | 21 Dec 2026 | [Frequency of All Digits](./01-Mathematics/DigitFrequency.java) | Easy | Frequency array | 🟠 |
| 09 | 22 Dec 2026 | [Reverse a Number](./01-Mathematics/ReverseNumber.java) | Easy | Digit reconstruction | 🟢 |
| 10 | 24 Dec 2026 | [Palindrome Number (LC 9)](./01-Mathematics/PalindromeNumber.java) | Easy | Full reversal | 🟢 |
| 11 | 25 Dec 2026 | [Armstrong Number](./01-Mathematics/ArmstrongNumber.java) | Easy | Math.pow() and custom powers | 🟢 |
| 12 | 26 Dec 2026 | [Reverse Integer (LC 7)](./01-Mathematics/ReverseInteger.java) | Medium | Signed reversal with overflow checks | 🟢 |
| 13 | 28 Dec 2026 | [Print All Divisors](./01-Mathematics/PrintDivisors.java) | Easy | Full range, half range and factor pairs in both discovery and ascending order | 🟠 |
| 14 | 30 Dec 2026 | [Count Divisors](./01-Mathematics/CountDivisors.java) | Easy | Brute force and square-root pairs | 🟢 |

### Status Guide

- 🟢 Solved independently
- 🟠 Solved with hints
- 🔴 Needed solution
- 🟡 In progress

## 5. Mistakes and Learnings

[Full examples, dry runs and corrections](./Notes/Mistakes.md)

### Time and Space Complexity

- Trace initialization, condition, update and loop body. Repeated division by 10 takes one step per digit.
- Add sequential costs and count the cost of each helper call inside a loop.
- Savings by a constant factor can improve speed while leaving Big O unchanged.
- A fixed ten-element array uses O(1) space. An array of length n uses O(n).
- Count active stack frames. Recursive digit traversal uses O(d) stack space for d digits.
- An infinite loop can reuse the same variables indefinitely.

### Mathematics

- `n % 10` extracts the last digit, `n / 10` removes it and `n * 10 + digit` appends a digit when the result fits.
- Zero is one even digit. A do-while loop processes it once.
- Start sums at 0 and products at 1. For positive n the digit count is floor(log₁₀(n)) + 1.
- For decimal digits, initialize the maximum to 0 and minimum to 9. Stop once both 9 and 0 appear.
- Counting occurrences usually needs every digit. An existence check can stop at the first match.
- A zero digit fixes the product, but the remaining digits still affect the sum.

### Palindrome Numbers

- Preserve the original for full reversal. Reject negative integers and positive integers ending in zero.
- Zero and all positive single digits are palindromes.
- Half reversal avoids overflow. Drop the middle digit for odd lengths. Both methods take O(d) time.

### Armstrong Numbers and Exponentiation

- Raise each digit to the number of digits. All single-digit non-negative integers qualify.
- Start repeated multiplication at 1L and accumulate in long. Stop if the non-negative sum exceeds the input.
- Repeated multiplication for d digits can cost O(d²). Cache powers for each digit at the same exponent to reduce this to O(d).
- Precomputation calculates values in advance. Memoization stores results on first use.

### Divisors

- [x] Print directly with a full or half-range scan in O(n) time and O(1) auxiliary space.
- [x] Print factor pairs in O(√n) time and O(1) auxiliary space. Skip the second factor if both factors match.
- [x] Print the same divisors in ascending order in O(√n) time and O(1) auxiliary space.
- [x] Count divisors with a full scan in O(n) time or square-root pairs in O(√n) time, both with O(1) auxiliary space. Count a perfect square's root once.

### Frequency Arrays

- Java initializes int arrays to zero. For non-negative n, `frequency[n % 10]++` uses a valid index in a ten-element array.
- Direct addressing gives O(1) lookup. Check the range before using a value as an index.

### Recursion and Bit Manipulation

- Choose a base case that preserves the operation. Make progress on every call to avoid StackOverflowError.
- Trace pending operations as calls return. Multiplication evaluates both operands even when the first is zero.
- `(n & 1) == 0` checks even parity. The ^ operator performs XOR.

### Java and Integer Overflow

- Division truncates toward zero. A nonzero remainder has the sign of the dividend.
- `Math.abs(Integer.MIN_VALUE)` stays negative. Signed reversal works directly with `x != 0`.
- Trailing zeros disappear after reversal. For unrestricted int inputs the reversed value may overflow.
- Check the prefix against MAX_VALUE / 10 and MIN_VALUE / 10 before multiplying. At equality, compare the digit with 7 or -8.
- When long is allowed, widen before multiplication. A long return type cannot fix an int overflow inside a helper.
- Math.pow() returns double. Use casts only when needed and check the target range.

### Problem-Solving Improvements

- Recheck constraints and test helper methods independently.
- Use descriptive names, remove redundant checks and document complexity for every approach.
- Distinguish special inputs from opportunities to stop early. Stop only when remaining data cannot affect the answer.

## 6. Milestones

- [x] Solve 10 problems
- [ ] Solve 25 problems
- [ ] Solve 50 problems
- [ ] Solve 100 problems
- [ ] Solve 150 problems
- [ ] Solve 200 problems
- [ ] Solve 250 problems
- [ ] Solve 300 problems
- [ ] Solve 350 problems
- [ ] Solve 400 problems
- [ ] Solve 450 problems
- [ ] Participate in first coding contest
- [ ] Complete first mock interview
- [ ] Complete full DSA revision