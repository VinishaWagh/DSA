import java.util.*;
public class FAQs {
    private static boolean canWePlace(int nums[], int dist, int cows){
        int last = nums[0];
        int cowsCount = 1;
        for(int i = 1; i < nums.length; i++){
            if(nums[i]-last >= dist){
                cowsCount++;
                last = nums[i];
            }
            else{
                continue;
            }
        }
        return cowsCount >= cows;
    }
    public static int aggressiveCows(int[] nums, int k) {
        Arrays.sort(nums);
        int low = 1, high = nums[nums.length-1];
        while(low <= high){
            int mid = low + (high-low)/2;
            if(canWePlace(nums, mid, k)){
                low = mid + 1;
            }
            else{
                high = mid - 1;
            }
        }
        return high;
    }
    public static void main(String args[]){
        int n = 6, k = 4;
        int nums[] = {0, 3, 4, 7, 10, 9};
        System.out.println(aggressiveCows(nums, k));
    }
}
