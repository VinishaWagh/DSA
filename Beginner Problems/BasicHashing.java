import java.util.HashMap;
import java.util.Map;
public class BasicHashing {
    public static int mostFrequentElement(int[] nums) {
        Map<Integer,Integer> map = new HashMap<>();
        for(int num : nums){
            map.put(num, map.getOrDefault(num, 0)+1);
        }
        int max = Integer.MIN_VALUE;
        int ans = 0;
        for(Map.Entry<Integer, Integer> e : map.entrySet()){
            if(e.getValue() > max){
                max = e.getValue();
                ans = e.getKey();
            }
        }
        return ans;
    }  
    public static int secondMostFrequentElement(int[] nums) {
        Map<Integer,Integer> map = new HashMap<>();
        for(int num : nums){
            map.put(num, map.getOrDefault(num, 0)+1);
        }
        int max = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;;
        int maxKey = -1;
        int secondMaxKey = -1;
        for(Map.Entry<Integer, Integer> e : map.entrySet()){
            if(e.getValue() > max){                
                secondMax = max;
                secondMaxKey = maxKey;
                max = e.getValue();
                maxKey = e.getKey();
            }
            else if(e.getValue() < max && e.getValue() > secondMax){
                secondMax = e.getValue();
                secondMaxKey = e.getKey();
            }
        }
        return secondMaxKey;
    }     
    public static int sumHighestAndLowestFrequency(int[] nums) {
      Map<Integer,Integer> map = new HashMap<>();
      for(int num : nums){
        map.put(num, map.getOrDefault(num, 0)+1);
      }
      int max = Integer.MIN_VALUE;
      int min = Integer.MAX_VALUE;
      for(Map.Entry<Integer, Integer> e : map.entrySet()){
        if(e.getValue() > max){
            max = e.getValue();
        }
        if(e.getValue() < min){
            min = e.getValue();
        }
      }
      return max+min;
    }
    public static void main(String args[]){
        int nums[] = {4, 4, 5, 5, 6};
        // System.out.println(mostFrequentElement(nums));
        // System.out.println(secondMostFrequentElement(nums));
        System.out.println(sumHighestAndLowestFrequency(nums));
    }
}
