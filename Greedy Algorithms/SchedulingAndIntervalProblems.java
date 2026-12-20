import java.util.*;

public class SchedulingAndIntervalProblems {
    public static long solve(int[] bt) {
        long sum = 0;
        Arrays.sort(bt);

        long waiting = 0;
        for (int i = 1; i < bt.length; i++) {
            waiting += bt[i - 1];
            sum += waiting;
        }

        return sum / bt.length;
    }

    public static int[] JobScheduling(int[][] Jobs) {
        int maxDeadline = 0;
        int totalProfit = 0;
        int jobs = 0;

        Arrays.sort(Jobs, (a, b) -> Integer.compare(b[2], a[2]));

        for (int i = 0; i < Jobs.length; i++) {
            maxDeadline = Math.max(maxDeadline, Jobs[i][1]);
        }

        int deadline[] = new int[maxDeadline + 1];

        for (int i = 0; i < Jobs.length; i++) {
            int latestSlot = Math.min(Jobs.length, Jobs[i][0]);
            for (int j = latestSlot; j >= 1; j++) {
                if (deadline[j] == 0) {
                    jobs++;
                    totalProfit += Jobs[i][2];
                    deadline[j] = 1;
                    break;
                }
            }
        }
        return new int[] { jobs, totalProfit };
    }

    public static int maxMeetings(int[] start, int[] end) {
        int meetings[][] = new int[start.length][2];

        for(int i = 0; i < meetings.length; i++){
            meetings[i][0] = start[i];
            meetings[i][1] = end[i];
        }

        int count = 1;
        Arrays.sort(meetings, (a, b) -> Integer.compare(a[1], b[1]));

        int endTime = meetings[0][1];
        for(int i = 1; i < meetings.length; i++){
            if(endTime < meetings[i][0]){
                count++;
                endTime = meetings[i][1];
            }
        }
        return count;
    }

    public static int MaximumNonOverlappingIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));

        int minimumCount = 0;
        int i = 1;
        int endTime = intervals[0][1];
        while(i < intervals.length){
            if(endTime > intervals[i][0]){
                minimumCount++;
                i++;
            }
            else{
                endTime = intervals[i][1];
                i++;
            }
        }
        return minimumCount;

    }

    public static void main(String args[]) {
        // int bt[] = {4, 1, 3, 7, 2}; //{2, 3, 4, 7}
        // System.out.println(solve(bt));

        // int Jobs[][] = { { 1, 1, 100 }, { 2, 2, 200 }, { 3, 3, 300 }, { 4, 4, 400 } };
        // int ans[] = JobScheduling(Jobs);
        // for (int n : ans)
        //     System.out.print(n + " ");

        // int Start[] = {1, 3, 0, 5, 8, 5};
        // int End[] = {2, 4, 6, 7, 9, 9};
        // System.out.println(maxMeetings(Start, End));


        int[][] Intervals = {{1, 2} , {2, 3} , {3, 4} ,{1, 3}};
        System.out.println(MaximumNonOverlappingIntervals(Intervals));

    }
}
