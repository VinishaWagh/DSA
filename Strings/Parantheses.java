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

    public static void main(String args[]) {
        String s = "((()))";
        // System.out.println(removeParantheses(s));
        // System.out.println(maxDepth(s));        
    }
}
