# 1961. Check If String Is a Prefix of Array

**Difficulty:** Easy  
**Topics:** String, Array, Greedy  
**Companies:** LeetCode

## Problem Statement

Given a string `s` and an array of strings `words`, determine whether `s` can be formed by concatenating the first `k` strings in `words`, where `k` is a positive integer.

Return `true` if `s` is a prefix string of `words`; otherwise, return `false`.

## Approach: Greedy + String Concatenation

We process the words sequentially, starting from the first element.

1. Initialize an empty `StringBuilder`.
2. Append each word to the result.
3. If the concatenated length equals the length of `s`, compare both strings.
4. If the concatenated length exceeds `s.length()`, return `false`.
5. If all words are processed without a match, return `false`.

## Java Solution

**File:** `Solution.java`

```java
class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();

        for (String word : words) {
            sb.append(word);

            if (sb.length() == s.length()) {
                return sb.toString().equals(s);
            }

            if (sb.length() > s.length()) {
                return false;
            }
        }

        return false;
    }
}
```

## Python Solution

```python
class Solution:
    def isPrefixString(self, s: str, words: List[str]) -> bool:
        result = ""

        for word in words:
            result += word

            if len(result) == len(s):
                return result == s

            if len(result) > len(s):
                return False

        return False
```

## Complexity Analysis

Let:
- `N` = length of string `s`.
- `M` = total number of characters across all words.

| Complexity | Value | Explanation |
|---|---|---|
| Time | O(N + M) | Characters are processed until a match or mismatch is found. |
| Space | O(N) | StringBuilder stores at most N characters. |

## Example

**Input:**
```text
s = "iloveleetcode"
words = ["i", "love", "leetcode", "apples"]
```

**Output:**
```text
true
```

**Explanation:**

Concatenating the first three words produces:

```text
"i" + "love" + "leetcode" = "iloveleetcode"
```

Therefore, the given string is a prefix string of the array.

## Key Takeaway

A prefix-based problem does not require sorting, searching, or rearranging elements.

The important idea is to preserve the original order and build the result incrementally.

---


**Ishwar Chandra Tiwari | CodeWithIshwar**

*Consistency. Patterns. Real Engineering Thinking.*
