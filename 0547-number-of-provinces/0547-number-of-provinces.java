class Solution {
    static int[] parent;

    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        parent = new int[n + 1];
        for (int i = 0; i <= n; i++) {
            parent[i] = i;
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (isConnected[i][j] == 1)
                    union(i + 1, j + 1);
            }
        }
        int count = 0;
        for (int i = 1; i <= n; i++) {
            if (parent[i] == i)
                count++;
        }
        return count;
    }

    private void union(int a, int b) {
        int leadA = find(a);
        int leadB = find(b);
        parent[leadA] = leadB;
    }

    private int find(int p) {
        if (parent[p] == p)
            return p;
        return find(parent[p]);
    }
}