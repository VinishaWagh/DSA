import java.util.*;
public class FAQs{
    public static int longestConsecutive(int[] nums) {
        int ans = 0;
        int count = 0;
        Arrays.sort(nums);
        System.out.println();
        for(int i = 0; i < nums.length-1; i++){
            if(nums[i] == nums[i+1]) continue;
            if(nums[i]+1 == nums[i+1]){
                count++;
            }
            else{
                count = 0;
            }
            ans = Math.max(ans, count);
        }
        return ans+1;
    }
    public static int longestSubarray(int[] nums, int k) {
       //Brute Force (will take O(n^2) minimum)

       //Optimized(for both positive and negative numbers)
       Map<Integer, Integer> map = new HashMap<>(); 
       int sum = 0, len = 0, maxLen = 0;
       for(int i = 0; i < nums.length; i++){
        sum += nums[i];
        if(sum == k){
            maxLen = Math.max(maxLen, i+1);
        }
        int rem = sum-k;
        if(map.containsKey(rem)){
            len = i - map.get(sum-k);
            maxLen = Math.max(maxLen, len);
        }
        if(!map.containsKey(sum)){
            map.put(sum, i);
        }
       }
       return maxLen;
    }
    public static int maxLen(int[] nums) {          //{1, 0, -4, 3, 1, 0}
        int sum = 0, len = 0, maxLength = 0;
        Map<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            sum += nums[i];                         //sum = 1
            if(sum == 0){
                maxLength = Math.max(maxLength, i+1);           //maxLen = 4
            }
            if(map.containsKey(sum)){
                len = i - map.get(sum);
                maxLength = Math.max(maxLength, len);       //maxLen = 1
            }
            if(!map.containsKey(sum)){
                map.put(sum, i); 
            }
        }
        return maxLength;
    }
    public static int subarraySum(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        int sum = 0, count = 0;
        map.put(0, 1);
        for(int i = 0; i < nums.length; i++){
            sum += nums[i];
            int rem = sum - k;
            if(map.containsKey(rem)){
                count += map.get(rem);
            }
            map.put(sum, map.getOrDefault(sum, 0)+1);
        }
        return count;
    }
    public static int subarraysWithXorK(int[] nums, int k) {
      Map<Integer, Integer> map = new HashMap<>();                  //{5, 2, 9}          
        int currXor = 0, count = 0;
        map.put(0, 1);
        for(int i = 0; i < nums.length; i++){
            currXor ^= nums[i];
            int rem = currXor^k;
            if(map.containsKey(rem)){
                count += map.get(rem);
            }
            map.put(currXor, map.getOrDefault(rem, 0)+1);
        }
        return count;
    }
    public static void main(String args[]){
        int nums[] = {5, 2, 9}; 
        int k = 7;          
        // System.out.println(longestConsecutive(nums));
        // System.out.println(longestSubarray(nums, k));
        // System.out.println(maxLen(nums));
        // System.out.println(subarraySum(nums, k));
        System.out.println(subarraysWithXorK(nums, k));

    }
}