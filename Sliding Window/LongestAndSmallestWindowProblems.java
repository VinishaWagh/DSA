import java.util.*;

public class LongestAndSmallestWindowProblems {
    public static int longestNonRepeatingSubstring(String s) {
        // Brute Force O(n^2) O(n)
        // Set<Character> map = new HashSet<>();
        // int maxLen = 0;
        // for(int i = 0; i < s.length(); i++){
        // for(int j = i; j < s.length(); j++){
        // char curr = s.charAt(j);
        // if(map.contains(curr)){
        // maxLen = Math.max(maxLen, j-i);
        // break;
        // }
        // map.add(curr);
        // }
        // }
        // return maxLen;

        // Optimal Appraoch
        int left = 0, right = 0;
        Set<Character> set = new HashSet<>();
        int maxLen = 0;
        while (right < s.length()) {
            char curr = s.charAt(right);
            while (set.contains(curr)) {
                if (left < s.length() && s.charAt(left) == curr) {
                    set.remove(curr);
                }
                left++;
            }
            set.add(curr);
            maxLen = Math.max(maxLen, right - left + 1);
            right++;
        }
        return maxLen;
    }

    public static int totalFruits(int[] fruits) {
        int left = 0;
        int right = 0;
        int count = 0;
        Map<Integer, Integer> map = new HashMap<>();
        while (right < fruits.length) {
            map.put(fruits[right], map.getOrDefault(fruits[right], 0) + 1);

            while (map.size() > 2) {
                if (left < fruits.length && map.get(fruits[left]) > 0) {
                    map.put(fruits[left], map.get(fruits[left]) - 1);
                    if (map.get(fruits[left]) == 0) {
                        map.remove(fruits[left]);
                    }
                    left++;
                }
            }
            count = Math.max(count, right - left + 1);
            right++;
        }
        return count;
    }

    public static int longestOnes(int[] nums, int k) {
        int left = 0;
        int right = 0;
        int count = 0;
        int maxLen = 0;

        while (right < nums.length) {
            if (nums[right] == 0) {
                count++;
            }

            while (left < nums.length && count > k) {
                if (nums[left] == 0) {
                    count--;
                }
                left++;
            }
            maxLen = Math.max(maxLen, right - left + 1);
            right++;
        }
        return maxLen;
    }

    public static int kDistinctChar(String s, int k) {
        Map<Character, Integer> map = new HashMap<>();
        int left = 0;
        int right = 0;
        int maxLen = 0;
        while (right < s.length()) {
            char ch = s.charAt(right);
            map.put(ch, map.getOrDefault(ch, 0) + 1);

            while (map.size() > k) {
                if (left < s.length() && map.get(s.charAt(left)) > 0) {
                    map.put(s.charAt(left), map.get(s.charAt(left)) - 1);
                }
                if (map.get(s.charAt(left)) == 0) {
                    map.remove(s.charAt(left));
                }
                left++;
            }
            maxLen = Math.max(maxLen, right - left + 1);
            right++;
        }
        if (map.size() < k)
            return -1;
        return maxLen;
    }

    public static int characterReplacement(String s, int k) {
        int left = 0;
        int right = 0;
        int hash[] = new int[26];
        int maxLen = 0;
        int changes = 0;
        int maxFreq = 0;

        while (right < s.length()) {
            int idx = s.charAt(right) - 'A';
            hash[idx]++;
            maxFreq = Math.max(maxFreq, hash[idx]);
            changes = (right - left + 1) - maxFreq;
            if (changes > k) {
                hash[s.charAt(left) - 'A']--;
                maxFreq = 0;
                left++;
                changes--;
            }
            if (changes <= k) {
                maxLen = Math.max(maxLen, right - left + 1);
            }
            right++;
        }
        return maxLen;
    }

    public static String minWindow(String s, String t) {
        int left = 0;
        int right = 0;
        int count = 0;
        int startIdx = 0;
        ;
        int minLen = Integer.MAX_VALUE;

        Map<Character, Integer> map = new HashMap<>();
        for (char ch : t.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        while (right < s.length()) {
            char ch = s.charAt(right);
            if (map.containsKey(ch) && map.get(ch) > 0) {
                count++;
            }
            map.put(ch, map.getOrDefault(ch, 0) - 1);

            while (count == t.length()) {
                if (minLen > (right - left + 1)) {
                    startIdx = left;
                    minLen = right - left + 1;
                }
                map.put(s.charAt(left), map.get(s.charAt(left)) + 1);
                if (map.containsKey(s.charAt(left)) && map.get(s.charAt(left)) > 0) {
                    count--;
                }
                left++;
            }
            right++;
        }
        return (minLen == Integer.MAX_VALUE) ? "" : s.substring(startIdx, startIdx + minLen);
    }

    public static String minWindowSub(String s1, String s2) {
        int right = 0;
        int startIdx = 0;
        int minLen = Integer.MAX_VALUE;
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

            if (ptr < s2.length()) {
                break;
            }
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
                minLen = end - right + 1;
            }
            right++;
        }
        return (minLen == Integer.MAX_VALUE) ? "" : s1.substring(startIdx, startIdx + minLen);
    }

    public static void main(String args[]) {
        // String S = "abcddabac";
        // System.out.println(longestNonRepeatingSubstring(S));

        // int fruits[] = {1, 2, 3, 2, 2};
        // System.out.println(totalFruits(fruits));

        // int nums[] = {0, 0, 1, 1, 1, 0, 1, 1, 1, 0, 0, 0, 0, 1, 1, 1, 1};
        // int k = 3;
        // System.out.println(longestOnes(nums, k));

        // String s = "aababbcaacc";
        // int k = 2;
        // System.out.println(kDistinctChar(s, k));

        // String s = "BAABAABBBAAA";
        // int k = 2;
        // System.out.println(characterReplacement(s, k));

        // String s = "ADOBECODEBANC";
        // String t = "ABC";
        // System.out.println(minWindow(s, t));

        String s1 = "fhhjkeejkdjjs";
        String s2 = "jkj";
        System.out.println(minWindowSub(s1, s2));
    }
}
