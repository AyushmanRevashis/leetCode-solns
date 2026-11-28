class Solution {
   public boolean validPath(int n, int[][] edges, int source, int destination) {
        List<List<Integer>> adj = new ArrayList<>();
        boolean[] visited = new boolean[n];
        for (int i = 0; i < n; i++) {
            List<Integer> list = new ArrayList<>();
            adj.add(list);
        }
        for (int i = 0; i < edges.length; i++) {
            int a = edges[i][0], b = edges[i][1];
            adj.get(a).add(b);
            adj.get(b).add(a);
        }
        dfs(source, visited, adj);

        return visited[destination];
    }

    private void dfs(int source, boolean[] visited, List<List<Integer>> adj) {
        visited[source] = true;
        for (int ele : adj.get(source)) {
            if (!visited[ele]) {
                dfs(ele, visited, adj);
            }
        }
    }
}
