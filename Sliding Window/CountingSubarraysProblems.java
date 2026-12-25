import java.util.Arrays;

public class CountingSubarraysProblems {
    public static int numberOfSubstrings(String s) {
        int right = 0;
        int count = 0;
        int hash[] = new int[3];
        Arrays.fill(hash, -1);
        while(right < s.length()){
            int idx = s.charAt(right) - 'a';
            hash[idx] = right;
            int mini = Integer.MAX_VALUE;
            while(hash[0] != -1 && hash[1] != -1 && hash[2] != -1){
                mini = Math.min(hash[0], Math.min(hash[1], hash[2]));
                count += mini+1; 
                break;
            }
            right++;
        }
        return count;
    }

    public static int numSubarraysWithSum(int[] nums, int goal) {
        return solve(nums, goal) - solve(nums, goal-1);
    }
    public static int solve(int nums[], int goal){
        if(goal < 0) return 0;

        int left = 0;
        int right = 0;
        int count = 0;
        int sum = 0;
        while(right < nums.length){
            sum += nums[right];
            while(sum > goal){
                sum -= nums[left];
                left++;
            }
            count += right-left+1;
            right++;
        }
        return count;        
    }

    public static int solve1(int nums[], int goal){
        if(goal < 0) return 0;

        int left = 0;
        int right = 0;
        int count = 0;
        int sum = 0;
        while(right < nums.length){
            sum += nums[right]%2;
            while(sum > goal){
                sum -= nums[left]%2;
                left++;
            }
            count += right-left+1;
            right++;
        }
        return count;        
    }

    public static int numberOfOddSubarrays(int[] nums, int k) {
        return solve1(nums, k) - solve1(nums, k-1);
    }

    public static void main(String args[]){
        // String s = "abcba";
        // System.out.println(numberOfSubstrings(s));

        // int nums[] = {1, 1, 0, 1, 0, 0, 1};
        // int goal = 3;
        // System.out.println(numSubarraysWithSum(nums, goal));

        int nums[] = {1, 1, 2, 1, 1};
        int k = 3;
        System.out.println(numberOfOddSubarrays(nums, k));
    }
}
