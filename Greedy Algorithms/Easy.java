import java.util.*;
public class Easy {
    public static int findMaximumCookieStudents(int[] Student, int[] Cookie) {
        Arrays.sort(Student);
        Arrays.sort(Cookie);

        int maximumCount = 0;
        int i = 0, j = 0;
        while(i < Student.length && j < Cookie.length){
            if(Student[i] <= Cookie[j]){
                maximumCount++;
                i++;
                j++;
            }
            else{
                j++;
            }
        }
        return maximumCount;
    }

    public static boolean lemonadeChange(int[] bills) {
        if(bills[0] > 5) return false;

        int fives = 0;
        int tens = 0;

        int i = 0;
        while(i < bills.length){
            if(bills[i] == 5){
                fives++;
                i++;
            }
            else if(bills[i] == 10){
                if(fives >= 1){
                    fives--;
                    tens++;
                    i++;
                }
                else{
                    return false;
                }
            }
            else{
                if(fives >= 1 && tens >= 1){
                    fives--;
                    tens--;
                    i++;
                }
                else if(fives >= 3){
                    fives -= 3;
                    i++;
                }
                else{
                    return false;
                }
            }
        }
        return true;
    }

    public static double fractionalKnapsack(int[] val, int[] wt, long cap) {
        int pairs[][] = new int[val.length][2];

        for(int i = 0; i < val.length; i++){
            pairs[i][0] = val[i];
            pairs[i][1] = wt[i];
        }

        Arrays.sort(pairs, (a,b) -> Double.compare((double) b[0]/(double) b[1] , (double) a[0]/(double) a[1]));
        double maxValue = 0;

        int i = 0;
        while(cap >= 0 && i < pairs.length){
            if(cap == 0) break;
            if(cap < pairs[i][1]){  
                double value = (double) pairs[i][0]/pairs[i][1];
                maxValue += value*cap;
                cap = 0;
                i++;
            }
            else{
                cap -= pairs[i][1];
                maxValue += pairs[i][0];
                i++;
            }
        }
        return maxValue;
    }

    public static boolean canJump(int[] nums) {
        int farthest = 0;
        for(int i = 0; i < nums.length; i++){
            if(i > farthest) return false;
            farthest = Math.max(farthest, nums[i]+i);
        }
        return (farthest >= nums.length-1);
    }
    public static void main(String args[]){
        // int Student[] = {1, 2};
        // int Cookie[] = {1, 2, 3};
        // System.out.println(findMaximumCookieStudents(Student, Cookie));

        // int bills[] = {5,5,5,5,20,20,5,5,5};
        // System.out.println(lemonadeChange(bills));

        // int val[] = {60,100,120};
        // int wt[] = {10,20,30};
        // int capacity = 50;
        // System.out.println(fractionalKnapsack(val, wt, capacity));

        int nums[] = {2, 3, 1, 1, 4};
        System.out.println(canJump(nums));

    }
}
