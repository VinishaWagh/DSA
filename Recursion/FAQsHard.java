import java.util.ArrayList;
import java.util.List;

public class FAQsHard {
    public static List<List<String>> partition(String s) {
        List<String> list = new ArrayList<>();
        List<List<String>> result = new ArrayList<>();
        backtrack(0, list, result, s);
        return result;
    }
    public static void backtrack(int idx, List<String> list, List<List<String>> result, String s){
        if(idx == s.length()){
            result.add(new ArrayList<>(list));
            return;
        }

        for(int i = idx; i < s.length(); i++){
            String str = s.substring(idx, i+1);
            if(isPalindrome(str)){
                list.add(str);
                backtrack(i+1, list, result, s);
                list.remove(list.size()-1);
            }
        }
        return;
    }
    public static boolean isPalindrome(String str){
        return new StringBuilder(str).reverse().toString().equals(str);
    }



    public boolean exist(char[][] board, String word) {
        
    }
    public static void main(String args[]){
        String s = "aabaa";
        List<List<String>> result = partition(s);
        System.out.println(result);
    }
}
