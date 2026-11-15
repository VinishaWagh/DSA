import java.util.*;
public class Fundamentals{
    public static int linearSearch(int nums[], int target) {
		//Your code goes here
        for(int i = 0; i < nums.length; i++){
            if(nums[i] == target){
                return i;
            }
        }
        return -1;
    }
    public static int largestElement(int[] nums) {
        int max = Integer.MIN_VALUE;
        for(int num : nums){
            max = Math.max(max, num);
        }
        return max;
    }
    public static int secondLargestElement(int[] nums) {
        int max = Integer.MIN_VALUE;
            int secondMax = Integer.MIN_VALUE;
            for(int num : nums){
                if(num > max){
                    secondMax = max;
                    max = num;
                }
                else if(num > secondMax && num < max){
                    secondMax = num;
                }
            }
        return secondMax;
    }
    public static int findMaxConsecutiveOnes(int[] nums) {
        int count = 0;
        int ans = 0;
        for(int i = 0; i < nums.length-1; i++){            
            if(nums[i] == 1){
                count++;
            }
            else{
                count = 0;
            }
            ans = Math.max(ans, count);
        }
        return ans;
    }
    public static void rotateArrayByOne(int[] nums) {
        int first = nums[0];
        for(int i = 1; i < nums.length; i++){
            nums[i-1] = nums[i];
        }
        nums[nums.length-1] = first;
        
    }
    public static void rotateArray(int[] nums, int k) {
        if(k > nums.length){
            k = k%nums.length;
        }
        int i = 0;
        int j = k-1;
        while(i < j){
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
            i++;
            j--;
        }
        int left = k, right = nums.length-1;
        while(left < right){
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
            left++;
            right--;
        }
        i = 0;
        j = nums.length-1;
        while(i < j){
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
            i++;
            j--;
        }

    }
    public static void main(String args[]){
        int nums[] = {1, 2, 3, 4, 5};
        // System.out.println(linearSearch(nums, 3));
        // System.out.println(largestElement(nums));
        // System.out.println(secondLargestElement(nums));
        // System.out.println(findMaxConsecutiveOnes(nums));
        // rotateArrayByOne(nums);
        rotateArray(nums, 4);
        for(int i = 0; i < nums.length; i++){
            System.out.print(nums[i] + " ");
        }
    }
}