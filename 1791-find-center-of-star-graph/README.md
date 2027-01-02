
# 1791. Find Center of Star Graph

**Difficulty:** Easy  
**Topics:** Graph, Array

## Problem
Given an undirected star graph with `n` nodes and `n - 1` edges, return the center node.

A star graph has one center node connected to every other node.

## Approach: First Two Edges

The center node must appear in every edge.

Therefore, comparing the first two edges is sufficient to identify the common node.

### Java Solution

```java
class Solution {
    public int findCenter(int[][] edges) {
        if (edges[0][0] == edges[1][0] ||
            edges[0][0] == edges[1][1]) {
            return edges[0][0];
        }

        return edges[0][1];
    }
}
```

## Example

**Input:**
```text
edges = [[1,2],[2,3],[4,2]]
```

**Output:**
```text
2
```

**Explanation:**

Node `2` is common to the first two edges and is therefore the center of the star graph.

## Complexity Analysis

| Complexity | Value | Explanation |
|---|---|---|
| Time | O(1) | Only the first two edges are checked. |
| Space | O(1) | No extra space is used. |

## Key Learning

A graph's structural properties can sometimes eliminate the need for traditional graph traversal.

For a valid star graph, two edges are enough to identify the center.

---


**Ishwar Chandra Tiwari | CodeWithIshwar**

Consistency. Patterns. Real Engineering Thinking.
