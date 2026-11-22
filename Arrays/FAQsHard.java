import java.util.*;
public class FAQsHard{

    public static List<Integer> majorityElementTwo(int[] nums) {
        //Brute Force
        Map<Integer, Integer> map = new HashMap<>();
        List<Integer> result = new ArrayList<>();
        for(int num : nums){
            map.put(num, map.getOrDefault(num, 0)+1);
        }
        for(Map.Entry<Integer, Integer> e: map.entrySet()){
            if(e.getValue() > nums.length/3){
                result.add(e.getKey());
            }
        }
        return result;

    }
    public static int[] findMissingRepeatingNumbers(int[] nums) {  
        //Using Maths Equations
        // int n = nums.length;
        // int sum = 0;
        // int sumOfN = (n*(n+1))/2;
        // int sum1 = 0;
        // int sumOfSquares = (n*(n+1)*(2*n + 1))/6;
        // for(int i = 0; i < n; i++){
        //     sum += nums[i];
        //     sum1 += nums[i]*nums[i];
        // }
        // int diff1 = sumOfN - sum;
        // int diff2 = sumOfSquares - sum1;
        // diff2 = diff2/diff1;
        // int missing = (diff1 + diff2)/2;
        // int repeating = Math.abs(diff1 - missing);
        // return new int[]{missing, repeating}; 
        
        //Using XOR
        int n = nums.length;
        int xr = 0;
        for(int i = 0; i < n; i++){
            xr = xr ^ nums[i];
            xr = xr ^ (i+1);
        }        
        int bitNo = 0;
        while(bitNo != 1){
            if((xr&(1 << bitNo)) != 0){
                break;
            }
            bitNo++;
        }
        int zeros = 0;
        int ones = 0;
        for(int i = 0; i < n; i++){
            if((nums[i]&(1 << bitNo)) == 1){
               ones = ones ^ nums[i];
            }
            else{
                zeros = zeros ^ nums[i];
            }
        }
        for(int i = 1; i <= n; i++){
            if((i&(1 << bitNo)) != 0){
                ones = ones ^ i;
            }
            else{
                zeros = zeros ^ i;
            }
        }
        int counter = 0;
        for(int i = 0; i < n; i++){
            if((nums[i] == zeros)) counter++;
        }
        return (counter == 2) ? new int[]{zeros, ones} : new int[]{ones, zeros};
    }
    public static long numberOfInversions(int[] nums) {
        //Brute Force (O(n^2))
        // long count = 0;
        // for(int i = 0; i < nums.length; i++){
        //     for(int j = i+1; j < nums.length; j++){
        //         if(nums[i] > nums[j]){
        //             count++;
        //         }
        //     }
        // }
        // return count;

        // Better Approach (O(nlogn))
        return mergeSort(nums, 0, nums.length-1); 

    }
    public static int mergeSort(int nums[], int low, int high){
        if(low >= high){
            return 0;
        }
        int mid = (low+high)/2;
        int val1 = mergeSort(nums, low, mid);
        int val2 = mergeSort(nums, mid+1, high);
        int ans = merge(nums, low, mid, high);
        return ans+val1+val2;
    }
    public static int merge(int nums[], int low, int mid, int high){
        int ans[] = new int[nums.length];                           //{6, 4, 1, 2, 7}
        int i = low, j = mid+1, k = 0;
        int count = 0;
        while(i <= mid && j <= high){
            if(nums[i] > 2*nums[j]){
                ans[k++] = nums[i++];
                count += (mid - i + 1);
            }
            else{
                ans[k++] = nums[j++];               
            }
        }
        while(i <= mid){
            ans[k++] = nums[i++];
        }
        while(j <= high){
            ans[k++] = nums[j++];
            count += (mid - i + 1);
        }
        return count;
    }
    public static int reversePairs(int[] nums) {
        //Brute Force O(n^2)
        // int count = 0;
        // for(int i = 0; i < nums.length-1; i++){
        //     for(int j = i+1; j < nums.length; j++){
        //         if(nums[i] > 2*nums[j]){
        //             count++;
        //         }
        //     }
        // }
        // return count;

        //Better Approach(merge sort) O(nlogn)
        int low = 0;
        int high = nums.length-1;
        return mergeSort(nums, low, high);
    }
    public static int maxProduct(int[] nums) {
        //Brute Force O(n^2)
        // if(nums.length == 1){
        //     return nums[0];
        // }
        // int max1 = 0, max2 = 0;
        // for(int i = 0; i < nums.length; i++){
        //     int maxProd = 1;
        //     for(int j = nums.length-1; j >= i; j--){
        //         maxProd *= nums[j];
        //         max1 = Math.max(max1, maxProd);
        //     }
        //     max2 = Math.max(max2, max1);
        // }
        // return max2;

        //Better Approach O(n)
        int prefix[] = new int[nums.length];
        int suffix[] = new int[nums.length];
        int prefixMax = Integer.MIN_VALUE;
        int suffixMax = Integer.MIN_VALUE;
        int max = Integer.MIN_VALUE;
        prefix[0] = nums[0];
        for(int i = 1; i < prefix.length; i++){
            prefix[i] = nums[i] * prefix[i-1];
            prefixMax = Math.max(prefixMax, prefix[i]);
        }
        suffix[nums.length-1] = nums[nums.length-1];
        for(int i = nums.length-2; i >= 0; i--){
            suffix[i] = nums[i]*suffix[i+1];
            suffixMax = Math.max(suffixMax, suffix[i]);
        }
        max = Math.max(prefixMax, suffixMax);
        return max;
    }
    public static void merge(int[] nums1, int m, int[] nums2, int n) {   
        //Naive Solution               
        // int i = 0, j = 0;       
        // int len = m;                                                                                          
        // while(i < len && j < n){
        //     if(nums2[j] < nums1[i]){
        //         for(int k = len; k > i; k--){
        //             nums1[k] = nums1[k-1];
        //         }
        //         nums1[i] = nums2[j];
        //         len++;
        //         j++;
        //     }
        //     i++;
        // }
        // while(j < n){
        //     nums1[len] = nums2[j];
        //     len++;
        //     j++;
        // }  
        
        // // Three Pointer Approach               
        int i = m-1, j = n-1, k = m+n-1;
        while(i >= 0 && j >= 0){
            if(nums1[i] > nums2[j]){
                nums1[k--] = nums1[i--];
            }
            else{
                nums1[k--] = nums2[j--];
            }
        }
        

    }
    public static void main(String args[]){
        // int nums[] = {5, 4, 4, 3, 3};
        // List<Integer> ans = majorityElementTwo(nums);
        // System.out.println(ans);
        // int res[] = findMissingRepeatingNumbers(nums);
        // for(int num : res){
        //     System.out.print(num + " ");
        // }
        // System.out.println(numberOfInversions(nums));
        // System.out.println(reversePairs(nums));
        // System.out.println(maxProduct(nums));
        int nums1[] = {-5, -2, 4, 5, 0, 0, 0};     
        int nums2[] ={-3, 1, 8};
        merge(nums1, 4, nums2, 3);
        for(int num : nums1){
            System.out.print(num + " ");
        }
    }
}