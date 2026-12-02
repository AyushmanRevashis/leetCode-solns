class Solution {
     class Triplet {
        int row;
        int col;
        int htDiff;

        Triplet(int row, int col, int htDiff) {
            this.row = row;
            this.col = col;
            this.htDiff = htDiff;
        }
    }

    public int minimumEffortPath(int[][] heights) {
        int m = heights.length, n = heights[0].length;
        int[][] efforts = new int[m][n];
        for (int[] rows : efforts) {
            Arrays.fill(rows, Integer.MAX_VALUE);
        }
        efforts[0][0] = 0;
        PriorityQueue<Triplet> pq = new PriorityQueue<>(
                (a, b) -> a.htDiff - b.htDiff);
        pq.add(new Triplet(0, 0, 0));
        while (pq.size() > 0) {
            Triplet current = pq.remove();
            int crow = current.row;
            int ccol = current.col;
            int chtDiff = current.htDiff;
            if ((crow - 1) >= 0) {
                int diff = Math.abs(heights[crow][ccol] - heights[crow - 1][ccol]);
                int effort = Math.max(diff, chtDiff);
                if (efforts[crow - 1][ccol] > effort) {
                    efforts[crow - 1][ccol] = effort;
                    pq.add(new Triplet(crow - 1, ccol, effort));
                }
            }
            if (crow + 1 < m) {
                int diff = Math.abs(heights[crow][ccol] - heights[crow + 1][ccol]);
                int effort = Math.max(diff, chtDiff);
                if (efforts[crow + 1][ccol] > effort) {
                    efforts[crow + 1][ccol] = effort;
                    pq.add(new Triplet(crow + 1, ccol, effort));
                }
            }
            if ((ccol - 1) >= 0) {
                int diff = Math.abs(heights[crow][ccol] - heights[crow][ccol - 1]);
                int effort = Math.max(diff, chtDiff);
                if (efforts[crow][ccol - 1] > effort) {
                    efforts[crow][ccol - 1] = effort;
                    pq.add(new Triplet(crow, ccol - 1, effort));
                }
            }
            if (ccol + 1 < n) {
                int diff = Math.abs(heights[crow][ccol] - heights[crow][ccol + 1]);
                int effort = Math.max(diff, chtDiff);
                if (efforts[crow][ccol + 1] > effort) {
                    efforts[crow][ccol + 1] = effort;
                    pq.add(new Triplet(crow, ccol + 1, effort));
                }
            }
        }

        return efforts[m - 1][n - 1];
    }
}