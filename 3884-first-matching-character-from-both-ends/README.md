# 3884. First Matching Character From Both Ends

**Difficulty:** Easy  
**Language:** Java  
**Topics:** String, Two Pointers

## Problem Statement

Given a string `s` of length `n` consisting of lowercase English letters, return the smallest index `i` such that:

```text
s[i] == s[n - i - 1]
```

If no such index exists, return `-1`.

## Approach: Linear Traversal

1. Calculate the length of the string.
2. Iterate through the string from left to right.
3. Compare the character at index `i` with its mirrored character at index `n - i - 1`.
4. Return the first matching index.
5. If no match is found, return `-1`.

## Java Solution

```java
class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();

        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == s.charAt(n - i - 1)) {
                return i;
            }
        }

        return -1;
    }
}
```

## Example 1

**Input:**
```text
s = "abcacbd"
```

**Output:**
```text
1
```

**Explanation:**

- Index 0: `a != d`
- Index 1: `b == b`

The first matching index is `1`.

## Example 2

**Input:**
```text
s = "abc"
```

**Output:**
```text
1
```

**Explanation:**

At index 1, both compared characters are `b`.

## Example 3

**Input:**
```text
s = "abcdab"
```

**Output:**
```text
-1
```

No matching characters are found at mirrored positions.

## Complexity Analysis

| Complexity | Value | Explanation |
|---|---|---|
| Time | O(n) | At most n character comparisons |
| Space | O(1) | Constant extra space |

## Key Takeaway

A simple linear traversal is sufficient. Since we need the smallest matching index, checking characters from left to right and returning immediately ensures the correct answer.

---

**Ishwar Chandra Tiwari | CodeWithIshwar**

*Consistency. Patterns. Real Engineering Thinking.*
