import java.util.*;

public class SubsequencePatternProblems {
    public static boolean checkSubsequenceSum(int[] nums, int k) {
        return solve(0, nums, 0, k);         
    }
    public static boolean solve(int idx, int nums[], int sum, int k){
        if(idx == nums.length){
            if(sum == k){
                return true;
            }
            return false;
        }
        if(solve(idx+1, nums, sum+nums[idx], k)) return true;
        if(solve(idx+1, nums, sum, k)) return true;
        return false;
    }

    public static int countSubsequenceWithTargetSum(int[] nums, int k) {
        return solve1(0, nums, 0, k);
    }
    public static int solve1(int idx, int nums[], int sum, int k){
        if(idx == nums.length){
            if(sum == k){
                return 1;
            }
            return 0;
        }
        int left = solve1(idx+1, nums, sum+nums[idx], k);
        int right = solve1(idx+1, nums, sum, k);

        return left+right;
    }

    public static List<String> generateBinaryStrings(int n) {
        List<String> list = new ArrayList<>();
        solve2(0, n, new String(""), list, 0);
        return list;
    }
    public static void solve2(int idx, int n, String s, List<String> list, int prev){
        if(idx == n){
            list.add(s);
            return;
        }
        String str = s;
        solve2(idx+1, n, str+"0", list, 0);
        if(prev != 1){
            solve2(idx+1, n, str+"1", list, 1);
        }
        return;
    }

    public static void main(String args[]){
        // int[] nums = {4, 2, 10, 5, 1, 3}; 
        // int k = 5;
        // System.out.println(checkSubsequenceSum(nums, k));
        // System.out.println(countSubsequenceWithTargetSum(nums, k));

        int n = 3;
        List<String> result = generateBinaryStrings(n);
        System.out.println(result);
    }
}
