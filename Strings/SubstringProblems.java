public class SubstringProblems {
    public static long countSubstrings(String s) {
        int result = 0;
        for (int i = 0; i < s.length(); i++) {
            int freq[] = new int[26];
            int ans = 0;
            for (int j = i; j < s.length(); j++) {
                int idx = s.charAt(j) - 'a';
                freq[idx]++;
                if (freq[idx] % 2 != 0) {
                    ans++;
                } else {
                    ans--;
                }
                if (ans <= 1)
                    result++;
            }
        }
        return result;
    }
    public static String longestPalindrome(String s) {
        int resLen = 0;
        String res = "";
        for(int i = 0; i < s.length(); i++){
            // for odd length
            int left = i, right = i;
            while(left >= 0 && right < s.length() && ((s.charAt(left)) == s.charAt(right))){
                if((right-left+1) > resLen){
                    res = s.substring(left, right+1);
                    resLen = right-left+1;
                }
                left--;
                right++;
            }
            //for even length
            left = i; 
            right = i+1;
            while(left >= 0 && right < s.length() && (s.charAt(left) == s.charAt(right))){
                if(right-left+1 > resLen){
                    res = s.substring(left, right+1);
                    resLen = right-left+1;
                }
                left--;
                right++;
            }
            
        }
        return res;
    }
    public static int beautySum(String s) {
        int sum = 0;
        for(int i = 0; i < s.length(); i++){
            int freq[] = new int[26];
            for(int j = i; j < s.length(); j++){
                int idx = s.charAt(j) - 'a';
                freq[idx]++;
            }
            int maxi = 0, mini = Integer.MAX_VALUE;
            for(int num : freq){
                if(num > 0){
                    mini = Math.min(mini, num);
                    maxi = Math.max(maxi, num);
                }
            }
            sum += (maxi-mini);
        }
        return sum;
    }
    public static void main(String args[]) {
        String s = "zzzz";
        // System.out.println(countSubstrings(s));
        // System.out.println(longestPalindrome(s));
        System.out.println(beautySum(s));
    }
}
