class Solution {
     public class Pair {
        int node;
        double prob;

        Pair(int node, double prob) {
            this.node = node;
            this.prob = prob;
        }
    }

    public double maxProbability(int n, int[][] edges, double[] succProb, int start_node, int end_node) {
        List<List<Pair>> adj = new LinkedList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int i = 0; i < edges.length; i++) {
            adj.get(edges[i][0]).add(new Pair(edges[i][1], succProb[i]));
            adj.get(edges[i][1]).add(new Pair(edges[i][0], succProb[i]));
        }
        double[] maxProb = new double[n];
        Arrays.fill(maxProb, 0);
        maxProb[start_node] = 1;
        PriorityQueue<Pair> pq = new PriorityQueue<>(
                (a, b) -> Double.compare(b.prob, a.prob));
        pq.add(new Pair(start_node, 1));
        while (pq.size() > 0) {
            Pair current = pq.remove();
            for (Pair p : adj.get(current.node)) {
                double totProb = current.prob * p.prob;
                if (maxProb[p.node] < totProb) {
                    maxProb[p.node] = totProb;
                    pq.add(new Pair(p.node, totProb));
                }
            }
        }
        return maxProb[end_node];
    }
}