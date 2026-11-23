import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class LogicBuilding {
    public static int searchInsert(int[] nums, int target) {
      int low = 0, high = nums.length-1;
      int curr = nums.length;
      while(low <= high){
        int mid = low + (high-low)/2;
        if(nums[mid] == target){
            return mid;
        }
        if(nums[mid] > target){
            high = mid - 1;
            curr = mid;
        }
        else{
            low = mid + 1; 
            curr = mid + 1;
        }
      }
      return curr;
    }
    public static int[] getFloorAndCeil(int[] nums, int x) {
       int low = 0, high = nums.length-1;
       int floor = -1, ceil = -1;
       while(low <= high){
        int mid = low + (high-low)/2;
        if(nums[mid] > x || nums[mid] == x){
            high = mid - 1;
            floor = nums[mid];
        }
        if(nums[mid] < x || nums[mid] == x){
            low = mid + 1;
            ceil = nums[mid];
        }
       }
       return new int[]{ceil, floor};
    }
    public static int[] searchRange(int[] nums, int target) {
        int low = 0, high = nums.length-1;         
        int start = -1, end = -1;
        while(low <= high){
            int mid = low + (high-low)/2;    
            if(nums[mid] == target){ 
                start = mid;
                end = mid;        
                while(low < start){
                    int mid2 = low + (start-low)/2;   
                    if(nums[mid2] == target){
                        start = mid2;                
                    }
                    else{
                        low = mid2 + 1;
                    }                   
                }
                while(end < high){                   
                    int mid3 = end + (high-end+1)/2;   
                    if(nums[mid3] == target){
                        end = mid3;                 
                    }
                    else{
                        high = mid3 - 1;
                    }                    
                }
                break;
            }
            else if (nums[mid] > target){
                high = mid - 1;
            }
            else{
                low = mid + 1;
            }
        }
        return new int[]{start, end};
    }
    public static int search(int[] nums, int k) {
        //find breaking point
       int low = 0, high = nums.length-1;
       int start1 = 0;
       int end2 = nums.length-1; 
       while(low < high){
        int mid = low + (high-low)/2;
        if(nums[mid] > nums[high]){
            low = mid + 1;
        }
        else{
            high = mid;
        }
       }
       int start2 = low;
       int end1 = low - 1;
       //first half
       while(start1 <= end1){
        int mid = start1 + (end1-start1)/2;
        if(nums[mid] == k){
            return mid;
        }
        else if(nums[mid] < k){
            start1 = mid + 1;
        }
        else{
            end1 = mid - 1;
        }
       }
       //second half
        while(start2 <= end2){
            int mid = start2 + (end2-start2)/2;
            if(nums[mid] == k){
                return mid;
            }
            else if(nums[mid] < k){
                start2 = mid + 1;
            }
            else{
                end2 = mid - 1;
            }
        }
       return -1;

    }
    public static boolean searchInARotatedSortedArrayII(int[] nums, int k) {
      int low = 0, high = nums.length-1;
      while(low <= high){
        int mid = low + (high-low)/2;
        if(nums[mid] == k){
            return true;
        }
        if(nums[low] == nums[mid] && nums[mid] == nums[high]){
            low++;
            high--;
            continue;
        }
        else if(nums[low] <= nums[mid]){
            if(nums[low] <= k && k <= nums[mid]){
                high = mid - 1;
            }
            else{
                low = mid + 1;
            }
        }
        else{
            if(nums[mid] <= k && k <= nums[high]){
                low = mid + 1;
            }
            else{
                high = mid - 1;
            }
        }
      }
      return false;
    }
    public static int findMin(ArrayList<Integer> arr) {
        int low = 0, high = arr.size()-1;
        while(low < high){
            int mid = low + (high-low)/2;
            if(arr.get(mid) > arr.get(high)){
                low = mid + 1;
            }
            else{
                high = mid;
            }
        } 
        return arr.get(low);     
    }
    public static int findKRotation(ArrayList<Integer> nums) {
        int low = 0, high = nums.size()-1;
        while(low < high){
            int mid = low + (high-low)/2;
            if(nums.get(mid) > nums.get(high)){
                low = mid + 1;
            }
            else{
                high = mid;
            }
        }
        return low;
    
    }
    public static int singleNonDuplicate(int[] nums) {
        if(nums.length == 1) return nums[0];
        if(nums[0] != nums[1]) return nums[0];
        if(nums[nums.length-1] != nums[nums.length-2]) return nums[nums.length-1];
        int low = 1, high = nums.length-2;
        while(low <= high){
            int mid = low + (high-low)/2;
            if(nums[mid] != nums[mid-1] && nums[mid] != nums[mid+1]){
                return nums[mid];
            }
            if((mid%2 == 1 && nums[mid] == nums[mid-1]) || (mid%2 == 0 && nums[mid] == nums[mid+1])){
                low = mid + 1;
            }
            else{
                high = mid - 1;
            }
        }
        return -1;
    }
    public static int countOccurrences(int[] arr, int target) {
        // Your code goes here
        int count = 0;
        int low = 0, high = arr.length-1;
        while(low <= high){
            int mid = low + (high-low)/2;
            if(arr[mid] == target){
                count++;
                int newHigh = mid - 1;
                int newLow = mid+1;
                while(newHigh >= 0 && arr[newHigh] == arr[mid]){
                    count++;
                    newHigh--;
                }
                while(newLow < arr.length && arr[newLow] == arr[mid]){
                    count++;
                    newLow++;
                }
                break;
            }
            else if(arr[mid] > target){
                high = mid - 1;
            }
            else{
                low = mid + 1;
            }
        }
        return count;
    }
    public static void main(String args[]){
        int nums[] = {1, 1, 2, 2, 3, 3, 4, 5, 5, 6, 6};
        // ArrayList<Integer> nums = new ArrayList<>(Arrays.asList(4, 5, 6, 7, 0, 1, 2, 3));
        // System.out.println(searchInsert(nums, 7));
        // getFloorAndCeil(nums, 5);
        // int ans[] = searchRange(nums, 8);
        // System.out.println("["+ ans[0]+ "," + ans[1]+ "]");
        // System.out.println(search(nums, 0));
        // System.out.println(searchInARotatedSortedArrayII(nums, 0));
        // System.out.println(findMin(nums));
        // System.out.println(findKRotation(nums));
        // System.out.println(singleNonDuplicate(nums));
        System.out.println(countOccurrences(nums, 1));


    }
}
