public class Fundamentals {
    public static int search(int[] nums, int target) {
       int low = 0, high = nums.length-1;
       while(low <= high){
        int mid = low + (high-low)/2;
        if(nums[mid] == target){
            return mid;
        }
        else if(nums[mid] <= target){
            low = mid + 1;
        }
        else{
            high = mid - 1;
        }
       }
       return -1;
    }
    public static int lowerBound(int[] nums, int x) {
       int low = 0, high = nums.length-1;       //[-1, -2, -2, -2] x = -2
       int curr = nums.length;
       while(low <= high){
        int mid = low + (high-low)/2;
        if(nums[mid] >= x){
            high = mid - 1;
            curr = mid;
        }
        else{
            low = mid+1;
        }
       }
       return curr;
    }
    public static int upperBound(int[] nums, int x) {
        int low = 0, high = nums.length-1;
        int curr = nums.length;
        while(low <= high){
            int mid = low + (high-low)/2;
            if(nums[mid] > x){
                high = mid - 1;
                curr = mid;
            }
            else{
                low = mid + 1;
            }
        }
        return curr;  
    }
    public static void main(String args[]){
        int nums[] = {3,5,8,15,19};
        // int target = -1;
        // System.out.println(search(nums, target));
        // System.out.println(lowerBound(nums, 2));
        System.out.println(upperBound(nums, 3));

    }
}
