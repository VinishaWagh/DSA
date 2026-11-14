import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
public class BasicMaths {
    public static int countDigit(int n){
        int count = 1;
        if(n == 0){
            return count; 
        }       
        while(n > 0){
            n = n/10;
            count++;
        }
        return count-1;
    }
    public static int countOddDigit(int n){
        int count = 1;
        if(n == 0){
            return count;
        }
        while(n > 0){
            n /= 10;
            if(n%2 != 0){
                count++;
            }
        }
        return count;
    }
    public static int reverseNumber(int n) {
        int num = 0;
        while(n > 0){
            int curr = n%10;
            num = num*10 + curr;
            n /= 10;
        }
        return num;
    }
    public static boolean isPalindrome(int n) {
        int num = n;
        int rev = 0;
        while(n > 0){
            int curr = n%10;
            rev = rev*10 + curr;
            n /= 10;
        }
        return num == rev;
    }
    public static int largestDigit(int n) {
        int max = Integer.MIN_VALUE;
        while(n > 0){
            int curr = n%10;
            max = Math.max(max, curr);
            n /= 10;
        }
        return max;
    }
    public static int factorial(int n) {
        if(n == 0 || n == 1){
            return 1;
        }
        return n * factorial(n-1);
    }
    public static boolean isArmstrong(int n) {
        int original = n;
        int count = 1;
        int num = n;
        int ans = 0;
        while(n > 0){
            n /= 10;
            count++;
        }
        while(num > 0){
            int curr = num%10;
            ans = ans + (int) Math.pow(curr, count-1);
            num /= 10;
        }
        return original == ans;
    }
    public static boolean isPerfect(int n) {
        int sum = 0;
        for(int i = 1; i < n; i++){
            if(n%i == 0){
                sum += i;
            }
        }
        return n == sum;
    }
    public static boolean isPrime(int n) {
        for(int i = 2; i < n; i++){
            if(n%i == 0){
                return false;
            }
        }
        return true;
    }
    public static int primeUptoN(int n) {
        int count = 0;
        for(int i = 2; i <= n; i++){
            if(isPrime(i)){
                count++;
            }
        }
        return count;
    }
    public static int GCD(int n1, int n2) {
        //Euclidean Algorithm
        while(n1 > 0 && n2 > 0){
            if(n1 > n2){
                n1 = n1%n2;
            }
            else{
                n2 = n2%n1;
            }
        }
        if(n1 == 0){
            return n2;
        }
        else{
            return n1;
        }
    }
    public static int LCM(int n1, int n2) {
        //Euclidean Algorithm
        return (n1/GCD(n1, n2))*n2;
    }
    public static int[] divisors(int n) {
        List<Integer> ans = new ArrayList<>();
        for(int i = 1; i < Math.sqrt(n); i++){
            if(n%i == 0){
                ans.add(i);
                if(i != n/i){
                    ans.add(n/i);
                }
            }
        }
        Collections.sort(ans);
        return ans.stream().mapToInt(Integer::intValue).toArray();

    }
    public static void main(String [] args){
        // System.out.println(countDigit(0));
        // System.out.println(countOddDigit(13579935));
        // System.out.println(reverseNumber(13579935));
        // System.out.println(isPalindrome(112221));
        // System.out.println(largestDigit(2346772));
        // System.out.println(factorial(3));
        // System.out.println(isArmstrong(153));
        // System.out.println(isPerfect(6));
        // System.out.println(isPrime(21));
        // System.out.println(primeUptoN(20));
        // System.out.println(GCD(20, 30));
        // System.out.println(LCM(12, 18));
        int arr[] = divisors(6);
        System.out.println(Arrays.toString(arr));
    }
}
