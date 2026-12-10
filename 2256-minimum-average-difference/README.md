# 2256. Minimum Average Difference

**Difficulty:** Medium  
**Topics:** Array, Prefix Sum

## Problem Statement

Given a 0-indexed integer array `nums`, calculate the average difference at every index.

The average difference is the absolute difference between:

- The average of the first `i + 1` elements.
- The average of the remaining `n - i - 1` elements.

Both averages are rounded down to the nearest integer.

If multiple indices have the same minimum average difference, return the smallest index.

## Approach: Prefix Sum

Instead of calculating the sum of both subarrays repeatedly, we use prefix sums to achieve an efficient solution.


### Algorithm

1. Calculate the total sum of the array.
2. Initialize `prefixSum = 0`.
3. Iterate through the array.
4. Add the current element to `prefixSum`.
5. Calculate the left average using `prefixSum / (i + 1)`.
6. Calculate the right average using `(totalSum - prefixSum) / (n - i - 1)`.
7. If the right subarray is empty, its average is `0`.
8. Calculate the absolute difference.
9. Update the minimum difference and result index.

## Java Solution

```java
class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;

        long totalSum = 0;

        for (int num : nums) {
            totalSum += num;
        }

        long prefixSum = 0;
        long minDifference = Long.MAX_VALUE;
        int result = 0;

        for (int i = 0; i < n; i++) {
            prefixSum += nums[i];

            long leftAverage = prefixSum / (i + 1);
            long rightAverage = 0;

            if (i < n - 1) {
                long suffixSum = totalSum - prefixSum;
                rightAverage = suffixSum / (n - i - 1);
            }

            long difference = Math.abs(
                leftAverage - rightAverage
            );

            if (difference < minDifference) {
                minDifference = difference;
                result = i;
            }
        }

        return result;
    }
}
```

## Python Solution

```python
class Solution:
    def minimumAverageDifference(self, nums: List[int]) -> int:
        n = len(nums)
        total_sum = sum(nums)

        prefix_sum = 0
        min_difference = float('inf')
        result = 0

        for i in range(n):
            prefix_sum += nums[i]

            left_average = prefix_sum // (i + 1)

            if i < n - 1:
                suffix_sum = total_sum - prefix_sum
                right_average = suffix_sum // (n - i - 1)
            else:
                right_average = 0

            difference = abs(left_average - right_average)

            if difference < min_difference:
                min_difference = difference
                result = i

        return result
```

## Example

**Input:**
```text
nums = [2, 5, 3, 9, 5, 3]
```

**Output:**
```text
3
```

**Explanation:**

The minimum average difference is `0`, which occurs at index `3`.

## Complexity Analysis

| Complexity | Value | Explanation |
|---|---|---|
| Time | O(n) | Two linear traversals |
| Space | O(1) | Constant extra space |

## Key Learnings

- Prefix Sum optimization
- Efficient subarray sum calculation
- Integer division and floor averages
- Handling empty subarrays
- Using `long` to prevent integer overflow in Java
- Maintaining the earliest index in case of ties

## Related Concepts

- Prefix Sum
- Array Traversal
- Running Sum
- Mathematical Optimization

---

**Ishwar Chandra Tiwari | CodeWithIshwar**

*Consistency. Patterns. Real Engineering Thinking.*
