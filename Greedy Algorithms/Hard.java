public class Hard {
    public static boolean isValid(String s){
        int low = 0;
        int high = 0;

        int i = 0;
        while(i < s.length()){
            char ch = s.charAt(i);
            if(ch == '('){
                low++;
                high++;
            }
            else if(ch == ')'){
                low--;
                high--;
            }
            else{
                low--;
                high++;
            }

            if(high < 0) return false;
            low = Math.max(low, 0);
            i++;
        }
        return (low == 0);
    }

    public static int jump(int[] nums) {
        if(nums.length == 1) return 0;
        return solve(nums, 0, 0);
    }
    public static int solve(int nums[], int idx, int jumps){
        if(idx >= nums.length-1) return jumps;

        int mini = Integer.MAX_VALUE;
        for(int i = 1; i <= nums[idx]; i++){
            mini = Math.min(mini, solve(nums, idx+i, jumps+1));
        }
        return mini;
    }

    public static int jumpII(int[] nums) {
        int left = 0;
        int right = 0;
        int jumps = 0;
        while(right < nums.length-1){
            int farthest = 0;
            for(int i = left; i <= right; i++){
                farthest = Math.max(farthest, nums[i]+i);
            }
            left = right+1;
            right = farthest;
            jumps++;
        }
        return jumps;
    }
    public static void main(String args[]){
        // String s = "(*))"; 
        // System.out.println(isValid(s));

        int nums[] = {2,3,1,1,4};
        // System.out.println(jump(nums));

        System.out.println(jumpII(nums));
    }
}
