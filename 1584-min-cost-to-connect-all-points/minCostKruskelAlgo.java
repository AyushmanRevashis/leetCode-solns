class Solution {
     class Triplet {
        int nodeIdx;
        int parentIdx;
        int wt;

        Triplet(int nodeIdx, int parentIdx, int wt) {
            this.nodeIdx = nodeIdx;
            this.parentIdx = parentIdx;
            this.wt = wt;
        }
    }

    static int[] parent;
    static int[] size;

    public int minCostConnectPoints(int[][] points) {
        int n = points.length;
        parent = new int[n];
        size = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }
        PriorityQueue<Triplet> pq = new PriorityQueue<>(
                (a, b) -> Integer.compare(a.wt, b.wt));
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int x1 = points[i][0];
                int y1 = points[i][1];
                int x2 = points[j][0];
                int y2 = points[j][1];
                int manDist = Math.abs(x2 - x1) + Math.abs(y2 - y1);
                pq.add(new Triplet(i, j, manDist));
            }
        }
        int sum = 0;
        while (pq.size() > 0) {
            Triplet front = pq.remove();
            int ndeIdx = front.nodeIdx;
            int prntIdx = front.parentIdx;
            int weight = front.wt;
            if (find(ndeIdx) != find(prntIdx)) {
                sum += weight;
                if (size[ndeIdx] > size[prntIdx]) {
                    union(ndeIdx, prntIdx);
                    size[ndeIdx] += size[prntIdx];
                } else {
                    union(prntIdx, ndeIdx);
                    size[prntIdx] += size[ndeIdx];
                }
            }
        }
        return sum;
    }

    private void union(int a, int b) {
        int leadA = find(a);
        int leadB = find(b);
        if (leadA != leadB) {
            if (size[leadA] > size[leadB]) {
                parent[leadB] = leadA;
                size[leadA] += size[leadB];
            } else {
                parent[leadA] = leadB;
                size[leadB] += size[leadA];
            }
        }
    }

    private int find(int p) {
        if (parent[p] == p)
            return p;
        return parent[p] = find(parent[p]);
    }
}
