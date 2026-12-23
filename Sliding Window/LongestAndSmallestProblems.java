public class LongestAndSmallestProblems {
    public static String minWindow(String s1, String s2) {
        int right = 0;
        int minLen = Integer.MAX_VALUE;

        int startIdx = 0;
        int endIdx = 0;
        while (right < s1.length()) {
            int ptr = 0;

            while (right < s1.length()) {
                if (s1.charAt(right) == s2.charAt(ptr)) {
                    ptr++;
                }
                if (ptr == s2.length())
                    break;
                right++;
            }

            if (ptr < s2.length())
                break;

            int end = right;
            while (ptr > 0) {
                if (s1.charAt(right) == s2.charAt(ptr - 1)) {
                    ptr--;
                    if (ptr == 0)
                        break;
                }
                right--;
            }

            if (minLen > (end - right + 1)) {
                startIdx = right;
                endIdx = end;
                minLen = (end - right + 1);
            }
            right++;
        }
        return (minLen == Integer.MAX_VALUE) ? "" : s1.substring(startIdx, endIdx + 1);
    }

    public static void main(String args[]) {
        String s1 = "oppopppopooopooopooo";
        String s2 = "ppooooo";
        System.out.println(minWindow(s1, s2));

    }
}
