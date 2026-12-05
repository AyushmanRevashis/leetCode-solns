class Solution {
      public class Triplet {
        int node;
        int cost;
        int stops;

        Triplet(int node, int cost, int stops) {
            this.node = node;
            this.cost = cost;
            this.stops = stops;
        }
    }

    public class Pair {
        int node;
        int cost;

        Pair(int node, int cost) {
            this.node = node;
            this.cost = cost;
        }
    }

    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        List<List<Pair>> adj = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int i = 0; i < flights.length; i++) {
            adj.get(flights[i][0]).add(new Pair(flights[i][1], flights[i][2]));
        }
        int[] ans = new int[n];
        ans[src] = 0;
        Arrays.fill(ans, Integer.MAX_VALUE);
        PriorityQueue<Triplet> pq = new PriorityQueue<>(
                (a, b) -> a.stops - b.stops);
        pq.add(new Triplet(src, 0, 0));
        while (pq.size() > 0) {
            Triplet front = pq.remove();
            int nde = front.node;
            int cost = front.cost;
            int stop = front.stops;
            if (stop == k + 1)
                continue;
            for (Pair p : adj.get(nde)) {
                if (ans[p.node] > p.cost + cost) {
                    ans[p.node] = p.cost + cost;
                    pq.add(new Triplet(p.node, p.cost + cost, stop + 1));
                }
            }
        }
        return ans[dst] == Integer.MAX_VALUE ? -1 : ans[dst];
    }
}