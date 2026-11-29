class Solution {
    static boolean ans;

    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new LinkedList<>();
        ans = true;
        for (int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] ele : prerequisites) {
            adj.get(ele[1]).add(ele[0]);
        }
        boolean[] vis = new boolean[numCourses];
        boolean[] path = new boolean[numCourses];
        for (int i = 0; i < numCourses; i++) {
            if (!vis[i]) {
                dfs(i, vis, adj, path);
            }
        }
        return ans;

    }

    private void dfs(int start, boolean[] vis, List<List<Integer>> adj, boolean[] path) {
        vis[start] = true;
        path[start] = true;
        for (int ele : adj.get(start)) {
            if (path[ele]) {
                ans = false;
                return;
            }
            if (!vis[ele] && !path[ele]) {
                dfs(ele, vis, adj, path);
            }
        }
        path[start] = false;
    }
}
