import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public class BasicRecursion {
    public static int NnumbersSum(int N) {
        //base case
        if(N == 0){
            return 0;
        }
        if(N == 1){
            return 1;
        }
        return N + NnumbersSum(N-1);
    }
    public static long factorial(int n) {
        if(n == 0 || n == 1){
            return 1;
        }
        return n * factorial(n-1);
    }
    private static int helper(int nums[], int index){
        if(index == nums.length){
            return 0;
        }
        return nums[index] + helper(nums, index+1);
    }
    public static int arraySum(int[] nums) {
        return helper(nums, 0);
    }
    private static ArrayList<Character> helper1(ArrayList<Character> s){
        
        if(s.size() <= 1){
            return new ArrayList<>(s);
        }
        char first = s.get(0);
        ArrayList<Character> subList = new ArrayList<>(s.subList(1, s.size()));
        ArrayList<Character> ans = helper1(subList);
        ans.add(first);
        return ans;
         
    }
    public static ArrayList<Character> reverseString(ArrayList<Character> s) {
        return helper1(s);
    }
    private static String helper2(String s){
        if(s.length() <= 1){
            return new String(s);
        }
        char first = s.charAt(0);
        String substr = s.substring(1, s.length());
        StringBuilder reversed = new StringBuilder(helper2(substr));
        reversed.append(first);
        return reversed.toString();
    }
    public static boolean palindromeCheck(String s) {
        String reversed = helper2(s);
        return s.equals(reversed);
    }
    private static boolean helper3(int num, int divisor){
        if(divisor*divisor > num){
            return true;
        }
        if(num%divisor == 0){
            return false;
        }
        return helper3(num, divisor+1);
    }
    public static boolean checkPrime(int num) {
        if(num < 2){
            return false;
        }
        return helper3(num, 2);
    }
    public static int[] reverseArray(int[] nums) {
        if(nums.length <= 1){
            return nums;
        }
        int result[] = new int[nums.length];
        int first = nums[0];
        int subArray[] = Arrays.copyOfRange(nums, 1, nums.length);
        int reversed[] = reverseArray(subArray);
        System.arraycopy(reversed, 0, result, 0, reversed.length);
        result[nums.length-1] = first;
        return result;
    }
    public static boolean isSorted(ArrayList<Integer> nums) {
        if(nums.size() < 2){
            return true;
        }
        if(nums.get(0) >= nums.get(1)){
            return false;
        }
        ArrayList<Integer> subList = new ArrayList<>(nums.subList(1, nums.size()));
        return isSorted(subList);
    }
    public static int addDigits(int num) {
        if(num < 10){
            return num;
        }
        int sum = 0;
        while(num > 0){
            sum += num%10;
            num /= 10;
        }
        return addDigits(sum);
    }
    public static int fib(int n) {
        if(n == 0){
            return 0;
        }
        if(n == 1){
            return 1;
        }
        return fib(n-1) + fib(n-2);
    }
    public static void main(String args[]){
        // int n = 4;
        int nums[] = {1, 2, 3};
        // System.out.println(NnumbersSum(n));
        // System.out.println(factorial(n));
        // System.out.println(arraySum(nums));

        // ArrayList<Character> s = new ArrayList<>(Arrays.asList('h', 'e', 'l', 'l', 'o'));
        // ArrayList<Character> result = reverseString(s);
        // System.out.println(result);

        // String s = "hannah";
        // System.out.println(palindromeCheck(s));
        // System.out.println(checkPrime(21));
        // int res[] = reverseArray(nums);
        // for(int i = 0; i < res.length; i++){
        //     System.out.print(res[i]+" ");
        // }
        // ArrayList<Integer> num = new ArrayList<>(Arrays.asList(1, 4, 5, 6, 9));
        // System.out.println(isSorted(num));
        // int num = 529;
        // System.out.println(addDigits(num));
        System.out.println(fib(6));
        

    }
}
