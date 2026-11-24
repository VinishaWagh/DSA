import java.util.*;
public class OnAnswers {
    public static int floorSqrt(int n) {
        int low = 1, high = n;
        while(low <= high){
            int mid = low + (high-low)/2;
            long val = mid*mid;
            if(val <= n){
                low = mid + 1;
            }
            else{
                high = mid-1;
            }
        }
        return high;
    }
    public static int NthRoot(int N, int M) {
        int ans = -1;
        int low = 1, high = M;
        while(low <= high){
            int mid = low + (high-low)/2;
            long val = 1;

            for(int i = 1; i <= N; i++) {
                val *= mid;

                if(val > M) break;
            }
            if(val == M){
                return mid;
            }
            else if(val < M){
                low = mid + 1;
            }
            else{
                high = mid - 1;
            }
        }
        return ans;
    }
    public static int smallestDivisor(int[] nums, int limit) {
        int maxi = 0;
        int ans = 0;
        for(int num : nums){
            maxi = Math.max(maxi, num);
        }
        int low = 1, high = maxi;
        while(low <= high){
            int mid = low + (high-low)/2;
            long sum = 0;
            for(int i = 0; i < nums.length; i++){
                sum += (long) ((nums[i]+mid-1)/mid);
            }
            if(sum <= limit){
                ans = mid;
                high = mid-1;
            }
            else{
                low = mid+1;
            }
        }
        return ans;
    }
    public static long totalHours(int nums[], int speed){
        long hours = 0;
        for(int num : nums){
            hours += (long) Math.ceil((long) num/speed);
        }
        return hours;
    }
    public static int minimumRateToEatBananas(int[] nums, int h) {
        int maxi = 0;
        int ans = 0;
        for(int num : nums){
            maxi = Math.max(maxi, num);
        }
        int low = 1, high = maxi;
        while(low <= high){
            int mid = low + (high-low)/2;
            long totHours = totalHours(nums, mid);
            if(totHours <= mid){
                low = mid + 1;
            }
            else{
                high = mid - 1;
            }
        }
        return high;
    }
    private static long helper(int nums[], int minDays, int k){
        int count = 0;
        long bouquets = 0;
        for(int num:nums){
            if(num <= minDays){
                count++;
                if(count == k){
                    bouquets++;
                    count = 0;
                }
            }
            else{
                count = 0;
            }
        }
        return bouquets;
    }
    public static int roseGarden(int n, int[] nums, int k, int m){
        int maxi = 0;
        for(int num: nums){
            maxi = Math.max(maxi, num);
        }
        int low = 1, high = maxi;
        int ans = -1;
        while(low <= high){
            int mid = low + (high-low)/2;
            long totalBouquets = helper(nums, mid, k);
            if(totalBouquets >= m){
                ans = mid;
                high = mid-1;
            }
            else{
                low = mid+1;
            }
        }
        return ans;
    }
    private static long findMinDays(int weights[], int capacity){
        int totalDays = 1;
        int sum = 0;
        for(int weight : weights){
            sum += weight;
            if(sum > capacity){
                totalDays++;
                sum = weight;
                continue;
            }
        }
        return totalDays;
    }
    public static int shipWithinDays(int[] weights, int days) {
        int maxi = 0;
        int sum = 0;
        for(int weight : weights){
            sum += weight;
            maxi = Math.max(maxi, weight);
        }
        int low = maxi, high = sum;
        while(low <= high){
            int mid = low + (high-low)/2;
            long minDays = findMinDays(weights, mid);
            if(minDays <= days){
                high = mid - 1;
            }
            else{
                low = mid + 1;
            }
        }
        return low;
    }
    public static int findKthPositive(int[] arr, int k) {
        // Your code goes here
        int low = 0, high = arr.length-1;
        int ans = 0;
        while(low <= high){
            int mid = low + (high-low)/2;
            int missing = arr[mid]-mid;
            if(missing < k){
                low = mid + 1;
            }
            else{
                high = mid - 1;
            }
        }
        return high + 1 + k;
    }
    private static long countPainters(int C[], long boards, int B){
        int painter = 1;
        long total = 0;

        for (int board : C) {
            long time = (long) board * B;

            if (total + time <= boards) {
                total += time;
            } else {
                painter++;
                total = time;
            }
        }
        return painter;
    }
    public static int paint(int A, int B, int[] C) {
        int maxi = 0;
        long sum = 0;

        for (int num : C) {
            maxi = Math.max(maxi, num);
            sum += (long) num * B;
        }
        long low = (long) maxi*B, high = sum;
        while(low <= high){
            long mid = low + (high-low)/2;
            long count = countPainters(C, mid, B);
            if(count <= A){
                high = mid - 1;
            }
            else{
                low = mid + 1;
            }
        }
        return (int)(low%10000003);
    }
    public static void main(String args[]){
        int N = 3, M = 27;
        int n = 49;
        int nums[] = {1, 10};
        int limit = 8;
        int h = 8;
        int m = 3, k = 2;
        int days = 5;
        // System.out.println(NthRoot(N, M));
        // System.out.println(floorSqrt(n));
        // System.out.println(smallestDivisor(nums, limit));
        // System.out.println(minimumRateToEatBananas(nums, h));

        // System.out.println(roseGarden(n, nums, k, m));

        // System.out.println(shipWithinDays(nums, days));
        // System.out.println(findKthPositive(nums, 6));
           System.out.println(paint(2, 5, nums));

    }
}
