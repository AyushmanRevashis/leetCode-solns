class Solution {
    static class Meeting {
        int start, end, position;

        Meeting(int start, int end, int position) {
            this.start = start;
            this.end = end;
            this.position = position;
        }
    }

    public int eraseOverlapIntervals(int[][] intervals) {
        int n = intervals.length;
        Meeting[] meetings = new Meeting[n];

        for (int i = 0; i < n; i++) {
            meetings[i] = new Meeting(intervals[i][0], intervals[i][1], i + 1);
        }
        Arrays.sort(meetings, (a, b) -> Integer.compare(a.end, b.end));

        List<Integer> selected = new ArrayList<>();
        selected.add(meetings[0].position);
        int lastFinish = meetings[0].end;
        int count = 1;

        for (int i = 1; i < n; i++) {
            if (meetings[i].start >= lastFinish) {
                selected.add(meetings[i].position);
                lastFinish = meetings[i].end;
                count++;
            }
        }

        return n - count;
    }
}