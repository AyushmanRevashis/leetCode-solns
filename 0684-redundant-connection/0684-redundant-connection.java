class Solution {
    int[] parent, size;

    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;
        parent = new int[n + 1];
        size = new int[n + 1];
        for (int i = 0; i <= n; i++) {
            parent[i] = i;
            size[i] = 1;
        }
        int[] ans = new int[2];
        for (int[] edge : edges) {
            int u = edge[0], v = edge[1];
            if (find(u) == find(v)) {
                ans[0] = u;
                ans[1] = v;
                break;
            } else {
                union(u, v);
            }
        }
        return ans;
    }

    private void union(int a, int b) {
        int leadA = find(a);
        int leadB = find(b);
        if (size[leadA] > size[leadB]) {
            parent[leadB] = leadA;
            size[leadA] += size[leadB];
        } else {
            parent[leadA] = leadB;
            size[leadB] += size[leadA];
        }

    }

    private int find(int p) {
        if (parent[p] == p)
            return p;
        return parent[p] = find(parent[p]);
    }
}