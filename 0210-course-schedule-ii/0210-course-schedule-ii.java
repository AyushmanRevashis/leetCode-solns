class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new LinkedList<>();
        for (int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }
        int[] inDeg = new int[numCourses];
        for (int[] ele : prerequisites) {
            adj.get(ele[1]).add(ele[0]);
            inDeg[ele[0]]++;
        }
        Queue<Integer> q = new LinkedList<>();
        List<Integer> ans = new LinkedList<>();
        for (int i = 0; i < numCourses; i++) {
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
        int[] ans2 = new int[ans.size()];
        for (int i = 0; i < ans.size(); i++) {
            ans2[i] = ans.get(i);
        }
        if (ans.size() != numCourses)
            return new int[0];
        return ans2;
    }
}