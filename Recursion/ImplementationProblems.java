import java.util.ArrayList;
import java.util.List;

public class ImplementationProblems {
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
    public static void main(String args[]){
        // double x = 2.0000;
        // int n = 10;
        // System.out.println(myPow(x, n));

        int n = 3;
        List<String> result = generateParenthesis(n);
        System.out.println(result);

    }
}
