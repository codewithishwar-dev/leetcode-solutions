
# 1844. Replace All Digits with Characters

**Difficulty:** Easy  
**Topics:** String, Simulation

## Problem
Given a string `s` containing lowercase English letters at even indices and digits at odd indices, replace every digit with the character obtained by shifting the previous character by that digit.

Return the modified string.

## Example 1

**Input:**
```text
s = "a1c1e1"
```

**Output:**
```text
"abcdef"
```

## Example 2

**Input:**
```text
s = "a1b2c3d4e"
```

**Output:**
```text
"abbdcfdhe"
```

## Approach: Character Arithmetic

1. Convert the input string into a character array.
2. Iterate through odd indices using `i += 2`.
3. Convert the digit into an integer by subtracting `'0'`.
4. Add the digit to the ASCII value of the previous character.
5. Replace the digit with the resulting character.
6. Return the modified string.

## Java Solution

```java
class Solution {
    public String replaceDigits(String s) {
        char[] chars = s.toCharArray();

        for (int i = 1; i < chars.length; i += 2) {
            int shift = chars[i] - '0';
            chars[i] = (char) (chars[i - 1] + shift);
        }

        return new String(chars);
    }
}
```

## Complexity Analysis

- **Time Complexity:** O(n) — Each character is processed at most once.
- **Space Complexity:** O(n) — A character array is used to store the modified string.

## Key Learnings

- Java character arithmetic.
- ASCII value manipulation.
- String to character array conversion.
- Iterating through alternate indices.

---

**Ishwar Chandra Tiwari | CodeWithIshwar**

***Consistency. Patterns. Real Engineering Thinking.***
