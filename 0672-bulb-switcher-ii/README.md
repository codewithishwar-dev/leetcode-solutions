# 672. Bulb Switcher II

**LeetCode:** [672. Bulb Switcher II](https://leetcode.com/problems/bulb-switcher-ii/)  
**Difficulty:** Medium  
**Topics:** Bit Manipulation, HashSet, Simulation, Math

## Problem Statement

There are `n` bulbs, all initially ON, and four buttons:

1. Flip all bulbs.
2. Flip bulbs at even positions.
3. Flip bulbs at odd positions.
4. Flip bulbs at positions `1, 4, 7, 10, ...`.

Perform exactly `presses` button presses and return the number of distinct possible bulb configurations.

## Approach: Bitmask + BFS

Represent each bulb configuration using an integer bitmask.

- `1` represents ON.
- `0` represents OFF.
- XOR (`^`) flips selected bits.
- HashSet stores unique configurations.

Since the button patterns repeat every 6 positions, we only need to track `min(n, 6)` bulbs.

We also account for exactly `presses` operations by processing one transition for every press.

## Java Solution

```java
import java.util.*;

class Solution {
    public int flipLights(int n, int presses) {

        n = Math.min(n, 6);

        Set<Integer> states = new HashSet<>();
        states.add((1 << n) - 1);

        int allMask = (1 << n) - 1;

        int evenMask = 0;
        int oddMask = 0;
        int threeMask = 0;

        for (int i = 0; i < n; i++) {
            if (i % 2 == 0) {
                oddMask |= (1 << i);
            } else {
                evenMask |= (1 << i);
            }

            if (i % 3 == 0) {
                threeMask |= (1 << i);
            }
        }

        for (int p = 0; p < presses; p++) {

            Set<Integer> nextStates = new HashSet<>();

            for (int state : states) {
                nextStates.add(state ^ allMask);
                nextStates.add(state ^ evenMask);
                nextStates.add(state ^ oddMask);
                nextStates.add(state ^ threeMask);
            }

            states = nextStates;
        }

        return states.size();
    }
}
```

## Complexity Analysis

Let `S` represent the number of unique states.

| Complexity | Value |
|---|---|
| Time | O(presses × S) |
| Space | O(S) |

Since there are at most 64 possible states, the solution is highly efficient.

## Example Walkthrough

**Input:**
```text
n = 3
presses = 1
```

**Possible configurations:**

```text
Button 1: [0, 0, 0]
Button 2: [1, 0, 1]
Button 3: [0, 1, 0]
Button 4: [0, 1, 1]
```

**Output:**
```text
4
```

## Key Learning

1. Bitmask representation simplifies state management.
2. XOR is useful for toggling bits.
3. HashSet eliminates duplicate configurations.
4. Periodicity can reduce a large problem to a small state space.
5. Exactly `presses` operations must be respected.

---

**Ishwar Chandra Tiwari | CodeWithIshwar**


*Consistency. Patterns. Real Engineering Thinking.*
