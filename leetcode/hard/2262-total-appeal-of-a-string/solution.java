class Solution {
    public long appealSum(String s) {
        int[] last = new int[26];
        java.util.Arrays.fill(last, -1);

        long total = 0;
        long cur = 0; // sum of appeals of all substrings ending at index i

        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';
            cur += i - last[c];
            last[c] = i;
            total += cur;
        }
        return total;
    }
}