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

        for (int i = 0; i < meetings.length; i++) {
            meetings[i][0] = start[i];
            meetings[i][1] = end[i];
        }

        int count = 1;
        Arrays.sort(meetings, (a, b) -> Integer.compare(a[1], b[1]));

        int endTime = meetings[0][1];
        for (int i = 1; i < meetings.length; i++) {
            if (endTime < meetings[i][0]) {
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
        while (i < intervals.length) {
            if (endTime > intervals[i][0]) {
                minimumCount++;
                i++;
            } else {
                endTime = intervals[i][1];
                i++;
            }
        }
        return minimumCount;

    }

    public static List<List<Integer>> merge(List<List<Integer>> intervals) {
        intervals.sort(Comparator.comparingInt(list -> list.get(0)));
        List<List<Integer>> result = new ArrayList<>();
        int start = intervals.get(0).get(0);
        int end = intervals.get(0).get(1);

        result.add(new ArrayList<>(Arrays.asList(start, end)));
        for (int i = 1; i < intervals.size(); i++) {
            if (intervals.get(i).get(0) <= end) {
                List<Integer> list = new ArrayList<>();
                result.remove(result.size() - 1);
                start = Math.min(start, intervals.get(i).get(0));
                end = Math.max(end, intervals.get(i).get(1));
                list.add(start);
                list.add(end);
                result.add(list);
            } else {
                List<Integer> list = new ArrayList<>();
                start = intervals.get(i).get(0);
                end = intervals.get(i).get(1);
                list.add(start);
                list.add(end);
                result.add(list);
            }
        }
        return result;
    }

    public static int[][] insertNewInterval(int[][] Intervals, int[] newInterval) {
        List<List<Integer>> result = new ArrayList<>();

        int i = 0;
        while((i < Intervals.length) && (Intervals[i][1] < newInterval[0])){
            result.add(new ArrayList<>(Arrays.asList(Intervals[i][0], Intervals[i][1])));
            i++;
        }

        int start = newInterval[0];
        int end = newInterval[1];

        while(i < Intervals.length && end >= Intervals[i][0]){
            start = Math.min(start, Intervals[i][0]);
            end = Math.max(end, Intervals[i][1]);
            i++;
        }
        result.add(new ArrayList<>(Arrays.asList(start, end)));

        while(i < Intervals.length){
            start = Intervals[i][0];
            end = Intervals[i][1];
            result.add(new ArrayList<>(Arrays.asList(start,end)));
            i++;
        }

        int ans[][] = new int[result.size()][2];
        for(int j = 0; j < ans.length; j++){
            ans[j][0] = result.get(j).get(0);
            ans[j][1] = result.get(j).get(1);
        }
        return ans;
    }

    public static void main(String args[]) {
        // int bt[] = {4, 1, 3, 7, 2}; //{2, 3, 4, 7}
        // System.out.println(solve(bt));

        // int Jobs[][] = { { 1, 1, 100 }, { 2, 2, 200 }, { 3, 3, 300 }, { 4, 4, 400 }
        // };
        // int ans[] = JobScheduling(Jobs);
        // for (int n : ans)
        // System.out.print(n + " ");

        // int Start[] = {1, 3, 0, 5, 8, 5};
        // int End[] = {2, 4, 6, 7, 9, 9};
        // System.out.println(maxMeetings(Start, End));

        // int[][] Intervals = {{1, 2} , {2, 3} , {3, 4} ,{1, 3}};
        // System.out.println(MaximumNonOverlappingIntervals(Intervals));

        // List<List<Integer>> intervals = new ArrayList<>(Arrays.asList(
        //         new ArrayList<>(Arrays.asList(1, 3)),
        //         new ArrayList<>(Arrays.asList(2, 6)),
        //         new ArrayList<>(Arrays.asList(8, 10)),
        //         new ArrayList<>(Arrays.asList(15, 18))));
        // List<List<Integer>> list = merge(intervals);
        // System.out.println(list);


        int[][] Intervals = { {1, 3} , {6, 9} };
        int[] newInterval = {2, 5};
        int ans[][] = insertNewInterval(Intervals, newInterval);
        for(int i = 0; i < ans.length; i++){
            for(int j = 0; j < 2; j++){
                System.out.print(ans[i][j] + " ");
            }
            System.out.println();
        }

    }
}
