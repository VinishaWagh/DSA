import java.util.*;

public class ImplementationProblems {
    public static final long MOD = 1000000007;
    public static double myPow(double x, int n){
        double ans = 1.0;
        long N = n;
        if(N < 0){
            ans = 1.0/x;
            N = -1*(N);
        }
        if(N == 0) return 1;
        while(N > 0){
            if(N%2 == 1){
                ans = ans*x;
                N--;
            }
            else{
                x = x*x;
                N = N/2;
            }
        }

        return (n > 0) ? ans : 1.0/ans;
    }
    public static List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        solve(n, n, new String(""), result);
        return result;
    }
    public static void solve(int open, int closed, String s, List<String> result){
        if(open == 0 && closed == 0){
            result.add(s);
            return;
        }
        if(open != 0){
            String newStr1 = s;
            newStr1 += "(";
            solve(open-1, closed, newStr1, result);
        }
        if(closed > open){
            String newStr2 = s;
            newStr2 += ")";
            solve(open, closed-1, newStr2, result);
        }
        return;
    }
    public static List<List<Integer>> powerSet(int[] nums) {
        List<Integer> list = new ArrayList<>();
        List<List<Integer>> result = new ArrayList<>();
        solve(0, nums, list, result);
        return result;
    }
    public static void solve(int idx, int nums[], List<Integer> list, List<List<Integer>> result){
        if(idx == nums.length){
            result.add(new ArrayList<>(list));
            return;
        }
        list.add(nums[idx]);
        solve(idx+1, nums, list, result);

        list.remove(list.size()-1);
        solve(idx+1, nums, list, result);
        return;
    }

    public static int countGoodNumbers(long n) {
        long evenIndexes = (n+1)/2;
        long oddIndexes = n/2;
        long evenWays = myPower(5, evenIndexes);
        long oddWays = myPower(4, oddIndexes);
        return (int)((evenWays*oddWays)%MOD);
    }
    public static long myPower(long base, long exp){
        long ans = 1;
        if(exp == 0) return 1;
        while(exp > 0){
            if(exp%2 == 0){
                ans = (base*base)%MOD;
                exp--;
            }
            else{
                ans = (ans*base)%MOD;
                exp = exp/2;
            }
        }
        return ans;
    }

    public static void reverseStack(Stack<Integer> stack){
        if(stack.size() == 1) return;
        int temp = stack.pop();
        reverseStack(stack);
        insert(stack, temp);
        return;
    }
    public static void insert(Stack<Integer> stack, int temp){
        if(stack.isEmpty()){
            stack.push(temp);
            return;
        }
        int val = stack.pop();
        insert(stack, temp);
        stack.push(val);
    }
    public static void main(String args[]){
        // double x = 2.0000;
        // int n = 10;
        // System.out.println(myPow(x, n));

        // int n = 3;
        // List<String> result = generateParenthesis(n);

        // int nums[] = {1, 2, 3};
        // List<List<Integer>> result = powerSet(nums);
        // System.out.println(result);

        // int n = 1;
        // System.out.println(countGoodNumbers(n));

        Stack<Integer> stack = new Stack<>();
        stack.push(4);
        stack.push(1);
        stack.push(3);
        stack.push(2);
        System.out.println(stack);
        reverseStack(stack);
        System.out.println(stack);

    }
}
