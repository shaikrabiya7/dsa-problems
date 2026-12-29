class Solution {
    private int maxProfit = 0;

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
        backtrack(n, adj, inDegree, score, visited, 1, 0);
        return maxProfit;
    }

    private void backtrack(int n, boolean[][] adj, int[] inDegree, int[] score,
                           boolean[] visited, int pos, int currentProfit) {
        if (pos > n) {
            maxProfit = Math.max(maxProfit, currentProfit);
            return;
        }

        for (int i = 0; i < n; i++) {
             if (!visited[i] && inDegree[i] == 0) {
                visited[i] = true;

                 for (int next = 0; next < n; next++) {
                    if (adj[i][next]) {
                        inDegree[next]--;
                    }
                }

                backtrack(n, adj, inDegree, score, visited, pos + 1, currentProfit + score[i] * pos);
                for (int next = 0; next < n; next++) {
                    if (adj[i][next]) {
                        inDegree[next]++;
                    }
                }
                visited[i] = false;
            }
        }
    }
}