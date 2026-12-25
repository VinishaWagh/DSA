import java.util.Arrays;

public class CountingSubarraysProblems {
    public static int numberOfSubstrings(String s) {
        int right = 0;
        int count = 0;
        int hash[] = new int[3];
        Arrays.fill(hash, -1);
        while(right < s.length()){
            int idx = s.charAt(right) - 'a';
            hash[idx] = right;
            int mini = Integer.MAX_VALUE;
            while(hash[0] != -1 && hash[1] != -1 && hash[2] != -1){
                mini = Math.min(hash[0], Math.min(hash[1], hash[2]));
                count += mini+1; 
                break;
            }
            right++;
        }
        return count;
    }
    public static void main(String args[]){
        String s = "abcba";
        System.out.println(numberOfSubstrings(s));
    }
}
