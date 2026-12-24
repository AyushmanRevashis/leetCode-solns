class Job {
    int id, deadline, profit;

    Job(int id, int deadline, int profit) {
        this.id = id;
        this.deadline = deadline;
        this.profit = profit;
    }
}

public class JobSequencing {

    static ArrayList<Integer> jobSequencing(int[] id, int[] deadline, int[] profit) {
        int n = id.length;
        Job[] jobs = new Job[n];
        int maxDeadline = 0;

        for (int i = 0; i < n; i++) {
            jobs[i] = new Job(id[i], deadline[i], profit[i]);
            maxDeadline = Math.max(maxDeadline, deadline[i]);
        }

        // Sort jobs by profit descending
        Arrays.sort(jobs, (a, b) -> b.profit - a.profit);

        // slot[i] stores the job id scheduled at time i
        int[] slot = new int[maxDeadline + 1];
        Arrays.fill(slot, -1);

        int count = 0, totalProfit = 0;

        for (Job job : jobs) {
            // Find the latest free slot before the deadline
            for (int t = Math.min(maxDeadline, job.deadline); t > 0; t--) {
                if (slot[t] == -1) {
                    slot[t] = job.id;
                    count++;
                    totalProfit += job.profit;
                    break;
                }
            }
        }

        return new ArrayList<>(Arrays.asList(count, totalProfit));
    }
