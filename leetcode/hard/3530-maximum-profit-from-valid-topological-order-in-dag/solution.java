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