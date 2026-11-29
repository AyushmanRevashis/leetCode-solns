class Solution {
     public List<Integer> eventualSafeNodes(int[][] graph) {
        int n = graph.length;
        List<List<Integer>> adj = new ArrayList<>();
        int[] inDeg = new int[n];
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int i = 0; i < n; i++) {
            for (int neighbor : graph[i]) {
                adj.get(neighbor).add(i);
                inDeg[i]++;
            }
        }
        Queue<Integer> q = new LinkedList<>();
        List<Integer> ans = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            if (inDeg[i] == 0) {
                q.add(i);
            }
        }
        while (q.size() > 0) {
            int u = q.remove();
            ans.add(u);
            for (int ele : adj.get(u)) {
                inDeg[ele]--;
                if (inDeg[ele] == 0) {
                    q.add(ele);
                }
            }

        }
        Collections.sort(ans);
        return ans;
    }
}