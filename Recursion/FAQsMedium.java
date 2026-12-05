import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FAQsMedium {
    public static List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<Integer> list = new ArrayList<>();
        List<List<Integer>> result = new ArrayList<>();
        backtrack(0, candidates, list, result, target);
        return result;
    }
    public static void backtrack(int idx, int candidates[], List<Integer> list, List<List<Integer>> result, int target){
        if(idx == candidates.length){
            if(target == 0){
                result.add(new ArrayList<>(list));
                
            }
            return;
        }

        if(target > 0){
            list.add(candidates[idx]);
            backtrack(idx, candidates, list, result, target-candidates[idx]);
            list.remove(list.size()-1);
        }
        backtrack(idx+1, candidates, list, result, target);

        return;
    }

    public static List<List<Integer>> combinationSum2(int[] candidates, int target) {
       List<Integer> list = new ArrayList<>();
       List<List<Integer>> result = new ArrayList<>();
       Arrays.sort(candidates);
       solve(0, candidates, 0, target, list, result);
       return result;

    }
    public static void solve(int idx, int candidates[], int sum, int target, List<Integer> list , List<List<Integer>> result){
        if (sum == target) {
            result.add(new ArrayList<>(list));
            return;
        }
        if(sum > target || idx == candidates.length) return;
        for(int i = idx; i < candidates.length; i++){
            if(i > idx && candidates[i] == candidates[i-1]) continue;

            list.add(candidates[i]);
            solve(i+1, candidates, sum+candidates[i], target, list, result);

            list.remove(list.size()-1);
        }       
        return;
        
    }

    public static List<Integer> subsetSums(int[] nums) {
        List<Integer> list = new ArrayList<>();
        backtrack1(0, nums, 0, list);
        return list;
    }
    public static void backtrack1(int idx, int nums[], int sum, List<Integer> list){
        if(idx == nums.length){
            list.add(sum);
            return;
        }
        int newSum = sum + nums[idx];
        list.add(newSum);
        backtrack1(idx+1, nums, newSum, list);
        list.remove(list.size()-1);
        backtrack1(idx+1, nums, sum, list);
        return;
    }

    public static List<List<Integer>> subsetsWithDup(int[] nums) {
        List<Integer> list = new ArrayList<>();
        List<List<Integer>> result = new ArrayList<>();
        backtrack2(0, nums, list, result);
        return result;
    }
    public static void backtrack2(int idx, int nums[], List<Integer> list, List<List<Integer>> result){
        result.add(new ArrayList<>(list));
        if(idx == nums.length){
            return;
        }
        for(int i = idx; i < nums.length; i++){
            if(i > idx && nums[i] == nums[i-1]) continue;

            list.add(nums[i]);
            backtrack2(i+1, nums, list, result);
            list.remove(list.size()-1);
        }
        return;
    }

    public static List<List<Integer>> combinationSum3(int k, int n) {
        List<Integer> list = new ArrayList<>();
        List<List<Integer>> result = new ArrayList<>();
        backtrack3(1, k, list, result, 0, n);
        return result;
    }
    public static void backtrack3(int idx, int k, List<Integer> list, List<List<Integer>> result, int sum, int n){
        if(list.size() == k){
            if(sum == n){
                result.add(new ArrayList<>(list));
            }
            return;
        }
        for(int i = idx; i <= 9; i++){
            if(i > n) break;
            int newSum = sum+i;
            list.add(i);
            backtrack3(i+1, k, list, result, newSum, n);
            list.remove(list.size()-1);
        }

        return;
    }
    public static void main(String args[]){
        // int nums[]= {2, 3, 5, 4};
        // int target = 7;
        // List<List<Integer>> list = combinationSum(nums, target);
        // System.out.println(list);


        // int candidates[] = {2, 1, 2, 7, 6, 1, 5};
        // int target = 8;
        // List<List<Integer>> list = combinationSum2(candidates, target);
        // System.out.println(list);

        // int nums[] = {2, 3};
        // List<Integer> list = subsetSums(nums);
        // System.out.println(list);

        // int nums[] = {1, 2, 2};
        // List<List<Integer>> list = subsetsWithDup(nums);
        // System.out.println(list);


        int k = 3 , n = 7;
        List<List<Integer>> list = combinationSum3(k, n);
        System.out.println(list);

    }
}
