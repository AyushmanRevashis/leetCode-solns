public class NMeetings {

    static class Meeting {
        int start, end, position;

        Meeting(int start, int end, int position) {
            this.start = start;
            this.end = end;
            this.position = position;
        }
    }

    static List<Integer> maxMeetings(int[] start, int[] end) {
        int n = start.length;
        Meeting[] meetings = new Meeting[n];

        for (int i = 0; i < n; i++) {
            // position is 1-based to match typical problem output
            meetings[i] = new Meeting(start[i], end[i], i + 1);
        }

        // Sort by end time ascending
        Arrays.sort(meetings, (a, b) -> Integer.compare(a.end, b.end));

        List<Integer> selected = new ArrayList<>();
        selected.add(meetings[0].position);
        int lastFinish = meetings[0].end;
        int count=0;

        for (int i = 1; i < n; i++) {
            if (meetings[i].start > lastFinish) {
                selected.add(meetings[i].position);
                lastFinish = meetings[i].end;
                count++;
            }
        }

        return selected;
    }
