class Solution {
    static int[] parent;
    static int[] size;
    static boolean[] parity;

    public boolean isBipartite(int[][] graph) {
        int n = graph.length;
        parent = new int[n];
        size = new int[n];
        parity = new boolean[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }
        for (int i = 0; i < n; i++) {
            for (int u : graph[i]) {
                if (i < u) {
                    if (find(i) == find(u)) {
                        if (parity[i] == parity[u])
                            return false;
                    } else {
                        union(i, u);
                    }

                }
            }
        }
        return true;
    }

    private void union(int a, int b) {
        int leadA = find(a);
        int leadB = find(b);
        if (leadA != leadB) {
            if (size[leadA] > size[leadB]) {
                parent[leadB] = leadA;
                size[leadA] += size[leadB];
                parity[b] = !parity[a];
            } else {
                parent[leadA] = leadB;
                size[leadB] += size[leadA];
                parity[a] = !parity[b];
            }
        }
    }

    private int find(int p) {
        if (parent[p] == p)
            return p;
        return parent[p] = find(parent[p]);
    }
}
