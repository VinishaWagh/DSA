public class Algorithms {
    public static void selectionSort(int nums[]){
        for(int i = 0; i < nums.length-2; i++){
            int mini = i;
            for(int j = i; j < nums.length; j++){
                if(nums[j] < nums[mini]){
                    int temp = nums[j];
                    nums[j] = nums[mini];
                    nums[mini] = temp;
                }
            }
        }
    }
    public static int[] bubbleSort(int nums[]){
        for(int i = 0; i < nums.length-1; i++){
            for(int j = 0; j < nums.length-i-1; j++){
                if(nums[j] > nums[j+1]){
                    int temp = nums[j+1];
                    nums[j+1] = nums[j];
                    nums[j] = temp;
                }
            }
        }
        return nums;
    }
    public static int[] insertionSort(int nums[]){
        for(int i = 0; i < nums.length; i++){
            int j = i;
            while(j > 0 && nums[j-1] > nums[j]){
                int temp = nums[j-1];
                nums[j-1] = nums[j];
                nums[j] = temp;
                j--;
            }
        }
        return nums;
    }
    public static int[] mergeSort(int nums[]){
        int low = 0;
        int high = nums.length-1;
        mergeSortParts(nums, low, high);
        return nums;
    }
    public static void mergeSortParts(int nums[], int low, int high){
        //Base Case
        if(low >=  high){
            return;
        }
        int mid =(low+high)/2;
        mergeSortParts(nums, low, mid);
        mergeSortParts(nums, mid+1, high);
        merge(nums, low, mid, high);
    }
    public static void merge(int nums[], int low, int mid, int high){
        int ans[] = new int[high-low + 1];
        int i = low, j = mid+1, k = 0;
        while(i <= mid && j <= high){
            if(nums[i] < nums[j]){
                ans[k] = nums[i];
                i++;
                k++;
            }
            else{
                ans[k] = nums[j];
                j++;
                k++;
            }
        }
        while(i <= mid){
            ans[k] = nums[i];
            i++;
            k++;
        }
        while(j <= high){
            ans[k] = nums[j];
            j++;
            k++;
        }
        for(int x = 0; x < ans.length; x++){
            nums[low + x] = ans[x];
        }
    }
    public static int[] quickSort(int[] nums) {
        int low = 0;
        int high = nums.length-1;
        quickSortAlgo(nums, low, high);
        return nums;
    }
    public static void quickSortAlgo(int nums[], int low, int high){
        if(low < high){
            int pivotIndex = findPivot(nums, low, high);
            quickSortAlgo(nums, low, pivotIndex-1);
            quickSortAlgo(nums, pivotIndex+1, high);
        }
    }
    public static int findPivot(int nums[], int low, int high){
        int i = low, j = high;
        int pivot = nums[low];
        while(i < j){
            while(nums[i] <= pivot && i <= high - 1){
                i++;
            }
            while(nums[j] > pivot && j >= low + 1){
                j--;
            }
            if(i < j){
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
            }
        }
        int temp = nums[low];
        nums[low] = nums[j];
        nums[j] = temp;
        return j;
    }
    public static void helper(int nums[], int idx){
        //Base Case
        if(idx == 1){
            return;
        }
        for(int i = 0; i < idx; i++){
            if(nums[i] > nums[i+1]){
                int temp = nums[i];
                nums[i] = nums[i+1];
                nums[i+1] = temp;
            }
        }
        helper(nums, idx-1);
    }
    public static int[] bubbleSortRec(int[] nums) {
        helper(nums, nums.length-1);
        return nums;

    }
    public static void helper1(int nums[], int idx){
        if(idx <= 0){
            return;
        }
        helper1(nums, idx-1);
        int i = idx;
        while(i > 0 && nums[i-1] > nums[i]){
            int temp = nums[i-1];
            nums[i-1] = nums[i];
            nums[i] = temp;
            i--;
        }
        
    }
    public static int[] insertionSortRec(int[] nums) {
        helper1(nums, nums.length-1);
        return nums;
    }
    public static void print(int nums[]){
        for(int i = 0; i < nums.length; i++){
            System.out.print(nums[i]+" ");
        }
    }
    
    public static void main(String args[]){
        int nums[] = {7, 4, 1, 5, 3};
        // selectionSort(nums);
        // bubbleSort(nums);
        // insertionSort(nums);
        // int ans[] = mergeSort(nums);
        // int ans[] = quickSort(nums);
        // int ans[] = bubbleSortRec(nums);
        int ans[] = insertionSortRec(nums);
        print(ans);
    }
}
