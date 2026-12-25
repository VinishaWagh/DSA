import java.util.*;

public class LongestAndSmallestWindowProblems {
    public static int longestNonRepeatingSubstring(String s) {
        //Brute Force O(n^2) O(n)
        // Set<Character> map = new HashSet<>();
        // int maxLen = 0;
        // for(int i = 0; i < s.length(); i++){
        //     for(int j = i; j < s.length(); j++){
        //         char curr = s.charAt(j);
        //         if(map.contains(curr)){
        //             maxLen = Math.max(maxLen, j-i);
        //             break;
        //         }
        //         map.add(curr);
        //     }
        // }
        // return maxLen;

        //Optimal Appraoch
        int left = 0, right = 0;
        Set<Character> set = new HashSet<>();
        int maxLen = 0;
        while(right < s.length()){
            char curr = s.charAt(right);
            while(set.contains(curr)){
                if(left < s.length() && s.charAt(left) == curr){
                    set.remove(curr);
                }
                left++;
            }
            set.add(curr);
            maxLen = Math.max(maxLen, right-left+1);
            right++;
        }
        return maxLen;
    }
    public static void main(String args[]){
        String S = "abcddabac";
        System.out.println(longestNonRepeatingSubstring(S));
    }
}
