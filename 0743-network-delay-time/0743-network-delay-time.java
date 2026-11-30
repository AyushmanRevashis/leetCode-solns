class Solution {
    public class Pair {
        int node;
        int time;

        Pair(int node, int time) {
            this.node = node;
            this.time = time;
        }
    }

    public int networkDelayTime(int[][] times, int n, int k) {
        List<List<Pair>> adj = new LinkedList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] time : times) {
            adj.get(time[0]).add(new Pair(time[1], time[2]));
        }
        int[] minTime = new int[n + 1];
        Arrays.fill(minTime, Integer.MAX_VALUE);
        minTime[k] = 0;
        PriorityQueue<Pair> pq = new PriorityQueue<>(
                (a, b) -> Integer.compare(a.time, b.time));
        pq.add(new Pair(k, 0));
        while (pq.size() > 0) {
            Pair current = pq.remove();
            for (Pair p : adj.get(current.node)) {
                int totTime = current.time + p.time;
                if (minTime[p.node] > totTime) {
                    minTime[p.node] = totTime;
                    pq.add(new Pair(p.node, totTime));
                }
            }
        }
        int max = 0;

        for (int i = 1; i <= n; i++) {
            if (minTime[i] == Integer.MAX_VALUE) {
                return -1; // some node is unreachable
            }
            max = Math.max(max, minTime[i]);
        }

        return max;
    }
}