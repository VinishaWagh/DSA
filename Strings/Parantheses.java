import java.util.*;

public class Parantheses {
    public static String removeParantheses(String s) {
        StringBuilder result = new StringBuilder();
        int bal = 0;
        for (char ch : s.toCharArray()) {
            if (ch == '(') {
                if (bal > 0) {
                    result.append(ch);
                }
                bal++;
            } 
            else {
                bal--;
                if (bal > 0) {
                    result.append(ch);
                }
            }
        }
        return result.toString();
    }
    public static int maxDepth(String s) {
        int ans = 0;
        int bal = 0;
        for(char ch : s.toCharArray()){
            if(ch == '('){
                bal++;
            }
            else{
                bal--;
            }
            ans = Math.max(ans, bal);
        }
        return ans;
    }
    public static int romanToInt(String s) {
        Map<Character, Integer> map = new HashMap<>();
        map.put('I', 1);
        map.put('V', 5);
        map.put('X', 10);
        map.put('L', 50);
        map.put('C', 100);
        map.put('D', 500);
        map.put('M', 1000);

        int ans = map.get(s.charAt(0));
        for(int i = 1; i < s.length(); i++){
            char ch = s.charAt(i);
            char prevCh = s.charAt(i-1);
            if(map.containsKey(ch)){
                if(map.get(ch) > map.get(prevCh)){
                    ans += map.get(ch) - 2*(map.get(prevCh));
                }
                else{
                    ans += map.get(ch);
                }
            }
        }
        return ans;
    }
    public static int myAtoi(String input) {
        int index = 0;
        long value = 0;
        int sign = 1;
        while(index < input.length() && input.charAt(index) == ' '){
            index++;
        }
        while(index < input.length() && ((input.charAt(index) == '-') || (input.charAt(index) == '+'))){
            if(input.charAt(index) == '-'){
                sign = -1;
            }
        }
        while(index < input.length()){
            char ch = input.charAt(index);
            if(ch < '0' || ch > '9'){
                break;
            }
            value =  value*10 + (ch-'0');
            if(sign == 1 && value > Integer.MAX_VALUE){
                return Integer.MAX_VALUE;
            }
            if(sign == -1 && -value < Integer.MIN_VALUE){
                return Integer.MIN_VALUE;
            }
            index++;
        }
        return (int)(sign*value);
    }

    public static void main(String args[]) {
        String s = "1337c0d3";
        // System.out.println(removeParantheses(s));
        // System.out.println(maxDepth(s));
        // System.out.println(romanToInt(s));
        System.out.println(myAtoi(s));
    }
}
