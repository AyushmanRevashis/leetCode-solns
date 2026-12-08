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

    public int minCostConnectPoints(int[][] points) {
        boolean[] vis = new boolean[points.length];
        PriorityQueue<Triplet> pq = new PriorityQueue<>(
                (a, b) -> Integer.compare(a.wt, b.wt));
        pq.add(new Triplet(0, 0, 0));
        int sum = 0;
        while (pq.size() > 0) {
            Triplet front = pq.remove();
            int ndeIdx = front.nodeIdx;
            int prntIdx = front.parentIdx;
            int weight = front.wt;
            if (vis[ndeIdx])
                continue;
            sum += weight;
            vis[ndeIdx] = true;
            for (int i = 0; i < points.length; i++) {
                if (i == ndeIdx || vis[i])
                    continue;
                int x1 = points[ndeIdx][0];
                int y1 = points[ndeIdx][1];
                int x2 = points[i][0];
                int y2 = points[i][1];
                int manDist = Math.abs(x2 - x1) + Math.abs(y2 - y1);
                pq.add(new Triplet(i, ndeIdx, manDist));
            }
        }
        return sum;
    }
}
