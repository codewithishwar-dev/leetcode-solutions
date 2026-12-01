
# 1201. Ugly Number III

**Platform:** LeetCode  
**Problem:** [1201. Ugly Number III](https://leetcode.com/problems/ugly-number-iii/)  
**Difficulty:** Medium

## Topics
- Binary Search
- Math
- Number Theory
- GCD
- LCM
- Inclusion-Exclusion Principle

## Problem

An ugly number is a positive integer divisible by `a`, `b`, or `c`.

Given four integers `n`, `a`, `b`, and `c`, return the nth ugly number.

## Approach: Binary Search + Inclusion-Exclusion

Instead of generating ugly numbers individually, we binary search for the smallest number that contains at least `n` ugly numbers.

### 1. Counting Ugly Numbers

For a given number `x`, calculate:

```text
count(x) =
    x/a + x/b + x/c
    - x/lcm(a,b)
    - x/lcm(b,c)
    - x/lcm(a,c)
    + x/lcm(a,b,c)
```

This uses the Inclusion-Exclusion Principle to avoid counting duplicates.

### 2. Binary Search

- If `count(mid) >= n`, search the left half.
- Otherwise, search the right half.
- The smallest valid number is the answer.

### 3. GCD and LCM

We calculate LCM using:

```text
LCM(a, b) = (a / GCD(a, b)) * b
```

Using `long` prevents integer overflow during calculations.

## Complexity Analysis

| Complexity | Value |
|---|---|
| Time | O(log(2 × 10^9)) |
| Space | O(1) |

## Example

**Input:**
```text
n = 3, a = 2, b = 3, c = 5
```

**Output:**
```text
4
```

**Explanation:**

The ugly numbers are:

```text
2, 3, 4, 5, 6, 8, 9, 10...
```

The third ugly number is `4`.

## Key Takeaways

- Binary Search on Answer
- Inclusion-Exclusion Principle
- GCD and LCM optimization
- Efficient counting instead of brute-force generation

---

**Ishwar Chandra Tiwari | CodeWithIshwar**

Consistency. Patterns. Real Engineering Thinking.
