class Solution {
  public boolean isBipartite(int[][] graph) {
        int n = graph.length;
        int[] color = new int[n];
        Arrays.fill(color, -1);
        for (int i = 0; i < n; i++) {
            if (color[i] == -1) {
                if (!bfs(i, color, graph)) {
                    return false;
                }
            }
        }
        return true;
    }

    private boolean bfs(int start, int[] color, int[][] graph) {
        Queue<Integer> q = new LinkedList<>();
        q.add(start);
        color[start] = 0;
        while (q.size() > 0) {
            int front = q.remove();
            for (int ele : graph[front]) {
                if (color[ele] == -1) {
                    q.add(ele);
                    color[ele] = 1 - color[front];
                } else if (color[ele] == color[front]) {
                    return false;
                }
            }
        }
        return true;
    }
}
