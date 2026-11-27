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
    public static double countGasStations(int arr[], double dist){
        int count = 0;
        for(int i = 1; i < arr.length-1; i++){
            int numberInBetween = (int) ((arr[i]-arr[i-1])/dist);
            if(arr[i+1]-arr[i] == numberInBetween*dist){
                count += numberInBetween-1;
            }
            else{
                count += numberInBetween;
            }
        }
        return count;
    }
    public static double minimiseMaxDistance(int[] arr, int k) {
        //Brute Force
        // int n = arr.length;
        // int howMany[] = new int[n-1];
        // int maxInd = -1;
        // for(int i = 1; i <= k; i++){
        //     double maxSection = -1;
        //     for(int j = 0; j < n-1; j++){
        //         double diff = (arr[j+1] - arr[j]);
        //         double sectionLength = diff/(howMany[j]+1);
        //         if(sectionLength > maxSection){
        //             maxSection = sectionLength;
        //             maxInd = j;
        //         }
        //     }
        //     howMany[maxInd]++;
        // }
        // double maxAns = -1;
        // for(int i = 0; i < n-1; i++){
        //     double diff = arr[i+1]-arr[i];
        //     double sectionLength = diff/(howMany[i]+1);
        //     maxAns = Math.max(maxAns, sectionLength);
        // }
        // return maxAns;

        //Priority Queue Approach
        // int n = arr.length;
        // int howMany[] = new int[n-1];
        // PriorityQueue<double[]> pq = new PriorityQueue<>((a, b) -> Double.compare(b[0], a[0]));
        // for(int i = 0; i < n-1; i++){
        //     double diff = arr[i+1]-arr[i];
        //     pq.add(new double[]{diff, i});
        // }
        // for(int i = 1; i <= k; i++){
        //     int maxInd = (int)pq.peek()[1];
        //     howMany[maxInd]++;
        //     double newSection = pq.poll()[0]/(howMany[maxInd]+1);
        //     pq.add(new double[]{newSection, maxInd});
        // }
        // return pq.poll()[0];


        //Binary Search 
        int maxi = 0;
        for(int i = 1; i < arr.length-1; i++){
            maxi = Math.max(maxi, arr[i+1]-arr[i]);
        }
        double low = 0, high = maxi;
        while(low <= high){
            double mid = low + (high-low)/2.0;
            double val = countGasStations(arr, mid);
            if(val >= k){
                low = mid + 1;
            }
            else{
                high = mid - 1;
                
            }
        }
        return high;
    }
    public static int  findK(int nums[], int mid){
        int total = 0;
        int count = 1;
        for(int i = 0; i < nums.length; i++){
            if(total + nums[i] <= mid){
                total += nums[i];
            }
            else{
                count++;
                total = nums[i];
            }
        }
        return count;
    }
    public static int largestSubarraySumMinimized(int[] a, int k) {
        int low = 0 , high = 0;
        for(int num : a){
            low = Math.max(num, low);
            high += num;
        }
        while(low <= high){
            int mid = low + (high-low)/2;
            int getK = findK(a, mid);
            if(getK > k){
                low = mid + 1;
            }
            else{
                high = mid - 1;
            }
        }
        return low;
    }
    public static void main(String args[]){
        int n = 6, k = 3;
        int nums[] = {1, 2, 3, 4, 5};
        int arr1[] = {2, 3, 6, 7, 9}, arr2[] = {1, 2, 3, 4, 5, 6 ,7, 8, 9, 10};
        // System.out.println(aggressiveCows(nums, k));
        // System.out.println(aggressiveCows(nums, k));
        // System.out.println(findPeakElement(nums));
        // System.out.println(median(arr1, arr2));
        // System.out.println(kthElement(arr1, arr2, k));
        // System.out.println(minimiseMaxDistance(arr2, k));
        System.out.println(largestSubarraySumMinimized(nums, k));
    }
}
