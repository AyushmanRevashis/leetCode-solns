class Solution {
      public int numIslands(char[][] grid) {
        int m = grid.length, n = grid[0].length, count = 0;
        boolean[][] vis = new boolean[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == '1' && !vis[i][j]) {
                    bfs(i, j, vis, grid);
                    count++;
                }
            }
        }
        return count;
    }

    public class Pair {
        int row;
        int col;

        Pair(int row, int col) {
            this.row = row;
            this.col = col;
        }
    }

    private void bfs(int i, int j, boolean[][] vis, char[][] grid) {
        int m = grid.length, n = grid[0].length;
        Queue<Pair> q = new LinkedList<>();
        vis[i][j] = true;
        q.add(new Pair(i, j));
        while (q.size() > 0) {
            Pair front = q.remove();
            int row = front.row;
            int col = front.col;
            if (row > 0) {
                if (!vis[row-1][col] && grid[row-1][col] == '1') {
                    q.add(new Pair(row-1, col));
                    vis[row-1][col] = true;
                }
            }
            if ((row + 1) < m) {
                if (!vis[row + 1][col] && grid[row + 1][col] == '1') {
                    q.add(new Pair(row + 1, col));
                    vis[row + 1][col] = true;
                }
            }
            if (col > 0) {
                if (!vis[row][col-1] && grid[row][col-1] == '1') {
                    q.add(new Pair(row, col-1));
                    vis[row][col-1] = true;
                }
            }
            if ((col + 1) < n) {
                if (!vis[row][col + 1] && grid[row][col + 1] == '1') {
                    q.add(new Pair(row, col + 1));
                    vis[row][col + 1] = true;
                }
            }

        }
    }
}