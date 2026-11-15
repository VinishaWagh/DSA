import java.util.*;
public class LogicBuilding {
    public static void moveZeroes(int[] nums) {
        for(int i = 0; i < nums.length; i++){
            if(nums[i] == 0){                              
                for(int j = i; j < nums.length-1; j++){
                    nums[j] = nums[j+1];                   
                }
                nums[nums.length-1] = 0;
            }
        }                                           
    }
    public static int removeDuplicates(int[] nums) {
        //Brute Force Approach    
        if (nums.length == 0) return 0;
        int count = nums.length;                                    
        for(int i = 0; i < count-1; i++){
            if(nums[i] == nums[i+1]){
                for(int j = i+1; j < count-1; j++){
                    nums[j] = nums[j+1];
                }
                count--;
                i--;                 
            }
        }
        return count;
    }
    public static int missingNumber(int[] nums) {
        Arrays.sort(nums);
        for(int i = 0; i < nums.length; i++){
            if(nums[i] != i){
                return i;
            }
        }
        return nums.length;
    }
    public static int[] unionArray(int[] nums1, int[] nums2) {
        int i = 0, j = 0;
        Set<Integer> set = new HashSet<>();
        while(i < nums1.length && j < nums2.length){
            if(nums1[i] < nums2[j]){
                set.add(nums1[i]);
                i++;
            }
            else if(nums1[i] == nums2[j]){
                set.add(nums1[i]);
                i++;
                j++;
            }
            else{
                set.add(nums2[j]);
                j++;
            }
        }
        while(i < nums1.length){
            set.add(nums1[i]);
            i++;
        }
        while(j < nums2.length){
            set.add(nums2[j]);
            j++;
        }
        int ans[] = new int[set.size()];
        int k = 0;
        for(int num : set){
            ans[k++] = num;
        }
        return ans;
    }
    public static int[] intersectionArray(int[] nums1, int[] nums2) {
        List<Integer> set = new ArrayList<>();
        int i  = 0, j = 0;
        while(i < nums1.length && j < nums2.length){
            if(nums1[i] == nums2[j]){
                set.add(nums1[i]);
                i++;
                j++;
            }
            else if(nums1[i] < nums2[j]){
                i++;
            }
            else{
                j++;
            }
        }
        int ans[] = new int[set.size()];
        int k = 0;
        for(int num : set){
            ans[k++] = num;
        }
        return ans;
    }
    public static void main(String args[]){
        int nums1[] = {-45, -45, 0, 0, 2};
        int nums2[] = {-50, -45, 0, 0, 5, 7};
        // moveZeroes(nums);
        
        // System.out.println(removeDuplicates(nums));
        // for(int i = 0; i < nums.length; i++){
            // System.out.print(nums[i]+" ");
        // }
        // System.out.println(missingNumber(nums));

        // int result[] = unionArray(nums1, nums2);
        int result[] = intersectionArray(nums1, nums2);
        for(int i = 0; i < result.length; i++){
            System.out.print(result[i]+" ");
        }

        
    }
}
