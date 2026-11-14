import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.HashMap;
import java.util.PriorityQueue;

public class BasicStrings {
    public static void reverseString(List<Character> s){
        int i = 0;
        int j = s.size() - 1;
        while(i <= j){
            char temp = s.get(i);
            s.set(i, s.get(j));
            s.set(j, temp);
            i++;
            j--;
        }
        for(int k = 0; k < s.size(); k++){
            System.out.print(s.get(k) + " ");
        }
    }
    public static boolean palindromeCheck(String s) {
        int i = 0;
        int j = s.length()-1;
        while(i < j){
            if(s.charAt(i) != s.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
    public static String largeOddNum(String s) {    
        int end = -1;
        for(int i = s.length()-1; i >= 0; i--){
            int curr = (int)s.charAt(i) - '0';
            if(curr%2 != 0){
                end = i;
                break;
            }
        }
        if(end == -1){
            return "";
        }
        int start = 0;
        while(start <= end && s.charAt(start) == '0'){
            start++;
        }
        return s.substring(start, end+1);
    }
    public static String longestCommonPrefix(String[] str) {
        StringBuilder ans = new StringBuilder();
        Arrays.sort(str);
        int i = 0, j = 0;
        while(i < str[0].length() && j < str[str.length-1].length()){
            if(str[0].charAt(i) != str[str.length-1].charAt(j)){
                break;
            }
            else{
                ans.append(str[0].charAt(i));
                i++;
                j++;
            }
        }
        return ans.toString();
    }
    public static boolean isomorphicString(String s, String t) {
        Map<Character, Character> front = new HashMap<>();
        Map<Character, Character> back = new HashMap<>();
        for(int i = 0; i < s.length(); i++){
            char from = s.charAt(i);
            char to = t.charAt(i);
            if(front.containsKey(from) && front.get(from) != to){
                return false;
            }
            if(back.containsKey(to) && back.get(to) != from){
                return false;
            }
            front.put(from, to);
            back.put(to, from);
        }
        return true;
        
    }
    //LOVED THISSSS!!
    public static boolean rotateString(String s, String goal) {
        return (s+s).contains(goal);
        
    }
    public static boolean anagramStrings(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }
        char sCharArray[] = s.toCharArray();
        char tCharArray[] = t.toCharArray();
        Arrays.sort(sCharArray);
        Arrays.sort(tCharArray);
        return Arrays.equals(sCharArray, tCharArray);
    }
    public static List<Character> frequencySort(String s) {
        Map<Character, Integer> map = new HashMap<>();
        for(int i = 0; i < s.length(); i++){
            char c = s.charAt(i);
            map.put(c, map.getOrDefault(c, 0)+1);
        }
        PriorityQueue<Map.Entry<Character, Integer>> maxHeap = new PriorityQueue<>((a,b) -> Integer.compare(b.getValue(), a.getValue()));
        maxHeap.addAll(map.entrySet());
        List<Character> result = new ArrayList<>();
        while(!maxHeap.isEmpty()){
            Map.Entry<Character, Integer> entry = maxHeap.poll();
            for(int i = 0; i < entry.getValue(); i++){
                result.add(entry.getKey());
            }
        }
        return result;

    }
    public static void main(String[] args){
        // List<Character> s = new ArrayList<>(Arrays.asList('h', 'e', 'l', 'l', 'o'));
        // String str = "537";
        // String[] str = {"dog" , "cat" , "animal", "monkey"};
        String s = "raaaajj";
        String  t = "nagaram";
        // String goal = "cdeab";
        // reverseString(s);
        // System.out.println(palindromeCheck(str));
        // System.out.println(largeOddNum(str));
        // System.out.println(longestCommonPrefix(str));
        // System.out.println(isomorphicString(s, t));
        // System.out.println(rotateString(s, goal));
        // System.out.println(anagramStrings(s, t));
        List<Character> ans = frequencySort(s);
        System.out.println(ans);

    }
}
