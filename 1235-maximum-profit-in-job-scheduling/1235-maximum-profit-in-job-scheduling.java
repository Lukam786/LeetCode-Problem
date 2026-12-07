
import java.util.*;

class Solution {

    static int binarySearch(int lo, int hi, Job[] jobs, int currEnd) {
        int ans = -1;

        while (lo <= hi) {

            int mid = lo + (hi - lo) / 2;

            if (jobs[mid].start >= currEnd) {
                ans = mid;
                hi = mid - 1;
            } else {
                lo = mid + 1;
            }
        }

        return ans;
    }

    static int rec(int i, Job[] jobs, int[] dp) {

        if (i == jobs.length) {
            return 0;
        }

        if (dp[i] != -1) {
            return dp[i];
        }

        // Skip current job
        int skip = rec(i + 1, jobs, dp);

        // Take current job
        int take = jobs[i].profit;

        int currEnd = jobs[i].end;

        int j = binarySearch(i + 1, jobs.length - 1, jobs, currEnd);

        if (j != -1) {
            take += rec(j, jobs, dp);
        }

        dp[i] = Math.max(skip, take);

        return dp[i];
    }

    public int jobScheduling(int[] startTime, int[] endTime, int[] profit) {

        int n = startTime.length;

        Job[] jobs = new Job[n];

        // Store all three values in one Job object
        for (int i = 0; i < n; i++) {
            jobs[i] = new Job(startTime[i], endTime[i], profit[i]);
        }

        // Sort jobs according to start time
        Arrays.sort(jobs, (a, b) -> Integer.compare(a.start, b.start));

        int[] dp = new int[n];
        Arrays.fill(dp, -1);

        return rec(0, jobs, dp);
    }
}

class Job {
    int start;
    int end;
    int profit;

    Job(int start, int end, int profit) {
        this.start = start;
        this.end = end;
        this.profit = profit;
    }
}
