class Solution {
    public int minLights(int[] a) {
        int n = a.length;
        int[] d = new int[n + 1];

        for (int i = 0; i < n; i++) {
            if (a[i] > 0) {
                int l = Math.max(0, i - a[i]);
                int r = Math.min(n - 1, i + a[i]);
                d[l]++;
                d[r + 1]--;
            }
        }

        boolean[] v = new boolean[n];
        int c = 0;
        for (int i = 0; i < n; i++) {
            c += d[i];
            if (c > 0) {
                v[i] = true;
            }
        }

        int ans = 0;
        int i = 0;
        while (i < n) {
            if (v[i]) {
                i++;
            } else {
                ans++;
                i += 3;
            }
        }

        return ans;
    }
}