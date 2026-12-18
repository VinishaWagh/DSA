import java.util.ArrayList;
import java.util.List;

public class Problems {
    public static int minBitsFlip(int start, int goal) {
        int xor = start ^ goal;
        int count = 0;
        while(xor != 0){
            xor = xor & (xor-1);
            count++;
        }
        return count;
    }

    public static int singleNumber(int[] nums) {
        int xor = 0;
        for(int num : nums){
            xor = xor ^ num;
        }
        return xor;
    }

    public static int singleNumberII(int[] nums) {
        int number = 0;
        for(int i = 0; i < 32; i++){
            int count = 0;
            for(int num : nums){
                int bitVal = (num & (1 << i));
                if(bitVal != 0) count++;
            }
            if(count%3 == 1){
                number  = number | (1 << i);
            }
        }
        return number;
    }

    public static int[] singleNumberIII(int[] nums) { 
        int xor = 0;
        for(int num : nums){
            xor ^= num;
        }
        int bitNo = 0;
        while((xor & (1 << bitNo)) == 0){
            bitNo++;
        }

        int zeroes = 0;
        int ones = 0;
        for(int num : nums){
            if((num & (1 << bitNo)) == 0){
                zeroes ^= num;
            }
            else{
                ones ^= num;
            }
        }
        return new int[]{zeroes, ones};
    }

    public static int divide(int dividend, int divisor) {
        if(dividend == divisor) return 1;
        boolean flag = ((divisor < 0 && dividend >= 0) || (divisor > 0 && dividend <= 0));

        long newDivisor = Math.abs((long) divisor);
        long newDividend = Math.abs((long) dividend);

        long ans = 0;
        while(newDividend >= newDivisor){
            int count = 0;
            while(newDividend > (newDivisor<<count+1)){
                count++;
            }

            newDividend -= (newDivisor<<count);
            ans += (1L << count);
        }
        if(ans > Integer.MAX_VALUE){
            return (flag) ? Integer.MIN_VALUE : Integer.MAX_VALUE;
        }

        return (flag) ? (int) (-1*ans) : (int) (ans);
    }

    public static List<List<Integer>> powerSet(int[] nums) {
        int n = nums.length;
        List<List<Integer>> result = new ArrayList<>();

        for(int i = 0; i < (1 << n); i++){
            List<Integer> list = new ArrayList<>();
            for(int j = n-1; j >= 0; j--){
                if((i & (1 << j)) != 0){
                    list.add(nums[j]);
                } 
            }
            result.add(list);
        }
        return result;
    }

    public static int findRangeXOR(int l, int r) {
        int leftXor = solve(l-1);
        int rightXor = solve(r);
        return leftXor ^ rightXor;
    }
    public static int solve(int num){
        if(num%4 == 0) return num;
        if(num%4 == 1) return 1;
        if(num%4 == 2) return num+1;
        else return 0;
    }
    public static void main(String args[]){
        // System.out.println(minBitsFlip(10, 7));

        // int nums[] = {2, 2, 3, 4, 4 ,5 , 5, 1, 8, 9, 1, 8, 9};
        // System.out.println(singleNumber(nums));

        // int nums[] = {2, 2, 2, 4, 5, 5, 5, 1, 9, 1, 1, 9, 9};
        // System.out.println(singleNumberII(nums));

        // int nums[] = {2, 2, 4, 5, 5, 1, 9, 1};
        // int ans[] = singleNumberIII(nums);
        // for(int n : ans){
        //     System.out.print(n + " ");
        // }

        // System.out.println(divide(10, 3));

        // int nums[] = {1, 2, 3};
        // List<List<Integer>> result = powerSet(nums);
        // System.out.println(result);

        System.out.println(findRangeXOR(3, 5));
        
    }
}
