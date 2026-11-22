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
    public static void main(String args[]){
        int nums[] = {5, 7, 7, 8, 8, 10};
        // System.out.println(searchInsert(nums, 7));
        // getFloorAndCeil(nums, 5);
        int ans[] = searchRange(nums, 8);
        System.out.println("["+ ans[0]+ "," + ans[1]+ "]");
    }
}
