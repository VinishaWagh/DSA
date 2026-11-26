import java.util.*;
public class FAQs {
    private static boolean canWePlace(int nums[], int dist, int cows){
        int last = nums[0];
        int cowsCount = 1;
        for(int i = 1; i < nums.length; i++){
            if(nums[i]-last >= dist){
                cowsCount++;
                last = nums[i];
            }
            else{
                continue;
            }
        }
        return cowsCount >= cows;
    }
    public static int aggressiveCows(int[] nums, int k) {
        Arrays.sort(nums);
        int low = 1, high = nums[nums.length-1];
        while(low <= high){
            int mid = low + (high-low)/2;
            if(canWePlace(nums, mid, k)){
                low = mid + 1;
            }
            else{
                high = mid - 1;
            }
        }
        return high;
    }
    public static int maxPages(int nums[], int pages){
        int studentCount = 1;
        int total = 0;
        for(int num : nums){
            if(num+total <= pages){
                total += num;
            }
            else{
                studentCount++;
                total = num;
            }
        }
        return studentCount;
    }
    public static int findPages(int[] nums, int m) {
        int maxi = 0;
        int sum = 0;
        for(int num : nums){
            maxi = Math.max(maxi, num);
            sum += num;
        }
        int low = maxi, high = sum;
        while(low <= high){
            int mid = low + (high-low)/2;
            int max = maxPages(nums, m);
            if(max > m){
                low = mid + 1;
            }
            else{
                high = mid - 1;
            }
        }
        return high;
    }
    public static int findPeakElement(int[] arr) {
        if(arr.length == 0) return 0;
        if(arr[0] > arr[1]) return 0;
        if(arr[arr.length-1] > arr[arr.length-2]) return arr.length-1;
        int low = 1, high = arr.length-2;
        while(low <= high){
            int mid = low + (high-low)/2;
            if(arr[mid] > arr[mid+1]){
                high = mid - 1;
            }
            else{
                low = mid + 1;
            }
        }
        return low;
    }
    public static double median(int[] arr1, int[] arr2) {
        if(arr1.length > arr2.length) return median(arr2, arr1);
        int n1 = arr1.length;
        int n2 = arr2.length;
        int leftSize = (n1+n2+1)/2;
        int low = 0, high = arr1.length;
        while(low <= high){
            int mid1= low + (high-low)/2;
            int mid2 = leftSize - mid1;
            int l1 = (mid1 == 0) ? Integer.MIN_VALUE : arr1[mid1-1];
            int l2 = (mid2 == 0) ? Integer.MIN_VALUE : arr2[mid2-1];
            int r1 = (mid1 == n1) ? Integer.MAX_VALUE : arr1[mid1];
            int r2 = (mid2 == n2) ? Integer.MAX_VALUE : arr2[mid2];
            if(l1 <= r2 && l2 <= r1){
                if((n1+n2)%2 == 0){
                    return (Math.max(l1, l2) + Math.min((double) r1, r2))/2;
                }
                else{
                    return Math.max(l1, l2);
                }
            }
            else if(l1 > r2){
                high = mid1 - 1;
            }
            else{
                low = mid1 + 1;
            }
        }
        return 0.0;
    }
    public static int kthElement(int[] a, int[] b, int k) {
        if(a.length > b.length) return kthElement(b, a, k);
        int n1 = a.length;
        int n2 = b.length;
        int low = Math.max(0, k-b.length);
        int high = Math.min(a.length, k);
        int leftSize = k;
        while(low <= high){
            int mid1 = low + (high-low)/2;
            int mid2 = leftSize - mid1;
            int l1 = (mid1 == 0) ? Integer.MIN_VALUE : a[mid1-1];
            int l2 = (mid2 == 0) ? Integer.MIN_VALUE : b[mid2-1];
            int r1 = (mid1 == n1) ? Integer.MAX_VALUE : a[mid1];
            int r2 = (mid2 == n2) ? Integer.MAX_VALUE : b[mid2];
            if(l1 <= r2 && l2 <= r1){
                return Math.max(l1, l2);
            }
            else if(l1 > r2){
                high = mid1 - 1;
            }
            else{
                low = mid1 + 1;
            }
        }
        return 0;
    }
    public static void main(String args[]){
        int n = 6, k = 5;
        int nums[] = {0, 3, 4, 7, 10, 9};
        int arr1[] = {2, 3, 6, 7, 9}, arr2[] = {1, 4, 8, 10};
        // System.out.println(aggressiveCows(nums, k));
        // System.out.println(aggressiveCows(nums, k));
        // System.out.println(findPeakElement(nums));
        // System.out.println(median(arr1, arr2));
        System.out.println(kthElement(arr1, arr2, k));
    }
}
