# Maximum Profit from Valid Topological Order in DAG

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

You are given a **Directed Acyclic Graph (DAG)** with `n` nodes labeled from `0` to `n - 1`, represented by a 2D array `edges`, where `edges[i] = [ui, vi]` indicates a directed edge from node `ui` to `vi`. Each node has an associated **score** given in an array `score`, where `score[i]` represents the score of node `i`.

You must process the nodes in a **valid topological order**. Each node is assigned a **1-based position** in the processing order.

The **profit** is calculated by summing up the product of each node's score and its position in the ordering.

Return the **maximum** possible profit achievable with an optimal topological order.

A **topological order** of a DAG is a linear ordering of its nodes such that for every directed edge `u → v`, node `u` comes before `v` in the ordering.

 

Original
Java
 **Example 1:** 

 **Input:** n = 2, edges = [[0,1]], score = [2,3]

 **Output:** 8

 **Explanation:** 

Node 1 depends on node 0, so a valid order is `[0, 1]`.

Node	Processing Order	Score	Multiplier	Profit Calculation
0	1st	2	1	2 × 1 = 2
1	2nd	3	2	3 × 2 = 6

The maximum total profit achievable over all valid topological orders is `2 + 6 = 8`.

 **Example 2:** 

 **Input:** n = 3, edges = [[0,1],[0,2]], score = [1,6,3]

 **Output:** 25

 **Explanation:** 

Nodes 1 and 2 depend on node 0, so the most optimal valid order is `[0, 2, 1]`.

Node	Processing Order	Score	Multiplier	Profit Calculation
0	1st	1	1	1 × 1 = 1
2	2nd	3	2	3 × 2 = 6
1	3rd	6	3	6 × 3 = 18

The maximum total profit achievable over all valid topological orders is `1 + 6 + 18 = 25`.

 

 **Constraints:** 

- `1 <= n == score.length <= 22`
- `1 <= score[i] <= 105`
- `0 <= edges.length <= n * (n - 1) / 2`
- `edges[i] == [ui, vi]` denotes a directed edge from `ui` to `vi`.
- `0 <= ui, vi < n`
- `ui != vi`
- The input graph is **guaranteed** to be a **DAG**.
- There are no duplicate edges.

## Solution

**Language:** Java  
**Runtime:** 2759 ms (beats 5.26%)  
**Memory:** 153.3 MB (beats 65.79%)  
**Submitted:** 2026-12-29T16:03:29.523Z  

```java
 import java.util.Arrays;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] inDegree = new int[n];
        boolean[][] adj = new boolean[n][n];

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            adj[u][v] = true;
            inDegree[v]++;
        }

        boolean[] visited = new boolean[n];
        int[] memo = new int[1 << n];
        Arrays.fill(memo, -1);

        return dfs(n, adj, inDegree, score, visited, 0, 1, memo);
    }

    private int dfs(int n, boolean[][] adj, int[] inDegree, int[] score,
                    boolean[] visited, int state, int pos, int[] memo) {
        if (pos > n) {
            return 0;
        }

        // Return cached result if we have already solved this exact set of visited nodes
        if (memo[state] != -1) {
            return memo[state];
        }

        int best = 0;
        for (int i = 0; i < n; i++) {
            if (!visited[i] && inDegree[i] == 0) {
                visited[i] = true;
                for (int next = 0; next < n; next++) {
                    if (adj[i][next]) {
                        inDegree[next]--;
                    }
                }

                int profit = score[i] * pos + dfs(n, adj, inDegree, score, visited, state | (1 << i), pos + 1, memo);
                best = Math.max(best, profit);

                // Backtrack
                for (int next = 0; next < n; next++) {
                    if (adj[i][next]) {
                        inDegree[next]++;
                    }
                }
                visited[i] = false;
            }
        }

        return memo[state] = best;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/maximum-profit-from-valid-topological-order-in-dag/)