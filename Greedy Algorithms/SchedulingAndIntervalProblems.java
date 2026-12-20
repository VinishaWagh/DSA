import java.util.*;

public class SchedulingAndIntervalProblems {
    public static long solve(int[] bt) {
        long sum = 0;
        Arrays.sort(bt);

        long waiting = 0;
        for(int i = 1; i < bt.length; i++){
            waiting += bt[i-1];
            sum += waiting;
        }

        return sum/bt.length;
    }
    public static void main(String args[]){
        int bt[] = {4, 1, 3, 7, 2};  //{2, 3, 4, 7}
        System.out.println(solve(bt));
    }
}
