class Solution {
    public int findContentChildren(int[] g, int[] s) {
        int i = 0, j = 0;
        int n = g.length, m = s.length;
        Arrays.sort(g);
        Arrays.sort(s);
        while (j < m && i < n) {
            if (g[i] <= s[j]) {
                i++;
            }
            j++;
        }
        return i;
    }
}