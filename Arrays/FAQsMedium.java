import java.util.*;
import java.util.concurrent.ArrayBlockingQueue;
public class FAQsMedium{
    public static int majorityElement(int[] nums) {
        //Brute Force                               {1, 1, 1, 2, 1, 2}         
        int ans = 0;
        for(int i = 0; i < nums.length; i++){   
            int count = 1;      
            for(int j = i+1; j < nums.length; j++){
                if(nums[i] == nums[j]){
                    count++;
                }
            }
            if(count > nums.length/2){
                ans = nums[i];
            }
        }
        return ans;
        
    }
    public static List<Integer> leaders(int[] nums) {
        List<Integer> list = new ArrayList<>();
        for(int i = 0; i < nums.length; i++){ 
            int ptr = nums.length-i-1;                   
            for(int j = i+1; j < nums.length; j++){
                if(nums[i] > nums[j]){
                    ptr--;
                }
            }
            if(ptr <= 0){
                list.add(nums[i]);
            }
        }
        return list;
    }
    public static int[] rearrangeArray(int[] nums) {      
        //Brute Force Approach          
        int positives[] = new int[nums.length/2];
        int negatives[] = new int[nums.length/2];
        int posPtr = 0, negPtr = 0;
        for(int i = 0; i < nums.length; i++){
            if(nums[i] < 0){
                negatives[negPtr++] = nums[i];
            }
            else{
                positives[posPtr++] = nums[i];
            }
        }

        int result[] = new int[nums.length];
        int i = 0, j = 0, resultPtr = 0;
        while(i < positives.length && j < negatives.length){
            result[resultPtr++] = positives[i];
            result[resultPtr++] = negatives[i];
            i++;
            j++;
        }
        return result;
    }
    public static List<Integer> spiralOrder(int[][] matrix) {
        int top = 0;
        int bottom = matrix.length-1;
        int left = 0;
        int right = matrix[0].length-1;
        List<Integer> list = new ArrayList<>();
        while(top <= bottom && left <= right){
            for(int i = left; i <= right; i++){
                list.add(matrix[top][i]);
            }
            top++;
            for(int i = top; i <= bottom; i++){
                list.add(matrix[i][right]);
            }
            right--;
            if(top <= bottom){
                for(int i = right; i >= left; i--){
                    list.add(matrix[bottom][i]);
                }
            }
            bottom--;
            if(left <= right){
                for(int i = bottom; i >= top; i--){
                    list.add(matrix[i][left]);
                }
            }
            left++;
        }
        return list;

    }
    public static int pascalTriangleI(int r, int c) {
        if(c == 1 || c == r){
            return 1;
        }
 
        return pascalTriangleI(r-1, c-1) + pascalTriangleI(r-1, c);
    }
    public static int[] pascalTriangleII(int r) {
        //Brute Force
        int ans[] = new int[r+1];
        for(int i = 1; i <= r; i++){
            ans[i] = pascalTriangleI(r, i);
        }
        return ans;
    }
    public static List<Integer> pascalTriangle(int r) {
        //Brute Force
        List<Integer> ans = new ArrayList<>();
        for(int i = 1; i <= r; i++){
            ans.add(pascalTriangleI(r, i));
        }
        return ans;
    }
    public static List<List<Integer>> pascalTriangleIII(int n) {
        //Brute Force
        List<Integer> row = new ArrayList<>();
        List<List<Integer>> result = new ArrayList<>();
        for(int i = 1; i <= n; i++){
            row = pascalTriangle(i);
            result.add(new ArrayList<>(row));
        }
        return result;
    }
    public static void rotateMatrix(int[][] matrix) {
        //Brute Force
        int temp[][] = new int[matrix[0].length][matrix.length];
        for(int i = 0; i < matrix.length; i++){
            for(int j = 0; j < matrix.length; j++){
                temp[i][j] = matrix[j][i];
            }
        }
        for(int i = 0; i < temp.length; i++){
            for(int j = 0; j < temp[0].length; j++){
                matrix[i][j] = temp[i][j];
            }
        }
    }
    public static void setZeroes(int[][] matrix) {
        //Brute Force 
        List<Integer> row = new ArrayList<>();
        List<Integer> col = new ArrayList<>();
        for(int i = 0; i < matrix.length; i++){
            for(int j = 0; j < matrix[0].length; j++){
                if(matrix[i][j] == 0){
                    row.add(i);
                    col.add(j);
                }
            }
        }
        int k = 0;
        while(k < row.size() && k < col.size()){
            for(int i = 0; i < matrix.length; i++){
                matrix[i][col.get(k)] = 0;
            }
            for(int j = 0; j < matrix[0].length; j++){
                matrix[row.get(k)][j] = 0;
            }
            k++;
        }
    }
    public static int[] twoSum(int[] nums, int target) {
        //Brute Force
        for(int i = 0; i < nums.length-1; i++){
            for(int j = i; j < nums.length; j++){
                if(nums[i]+nums[j] == target){
                    return new int[]{i, j};
                }
            }
        }
        return new int[]{};
    }
    public static List<List<Integer>> threeSum(int[] nums) {
        // //Brute Force        
        // List<List<Integer>> result= new ArrayList<>();
        // for(int i = 0; i < nums.length-2; i++){
        //     for(int j = i+1; j < nums.length-1; j++){
        //         for(int k = j+1;k < nums.length; k++){
        //             if(nums[i]+nums[j]+nums[k] == 0){
        //                 List<Integer> ans = new ArrayList<>();
        //                 ans.add(nums[i]);
        //                 ans.add(nums[j]);
        //                 ans.add(nums[k]);
        //                 result.add(new ArrayList<>(ans));
        //             }
        //         }
        //     }
        // }
        // return result;

        //Optimized
        
        Set<List<Integer>> res = new HashSet<>();                           //{-1,0,1,2,-1,-4}
        for(int i = 0; i < nums.length; i++){
            Set<Integer> set = new HashSet<>();
            for(int j = i+1; j < nums.length; j++){             
                int third = -(nums[i]+nums[j]);                                  // set [0, 1, 2, -1]
                if(set.contains(third)){                           
                    List<Integer> sub = new ArrayList<>();                      
                    sub.add(nums[i]);                                           //sub[-1]
                    sub.add(nums[j]);                                           //sub[-1]
                    sub.add(-(nums[i]+nums[j]));                                //sub[2]
                    Collections.sort(sub);                                      //[-1, -1, 2]
                    res.add(new ArrayList<>(sub));                              //res[[-1 0 1][-1, -1, 2][]]    
                }
                set.add(nums[j]);
            }
        }
        return new ArrayList<>(res);
    }
    public static List<List<Integer>> fourSum(int[] nums, int target) {
        //Brute Force
        // Set<List<Integer>> res = new HashSet<>();
        // for(int i = 0; i < nums.length; i++){
        //     for(int j = i+1; i < nums.length; j++){
        //         for(int k = j+1; k < nums.length; k++){
        //             for(int l = k+1; k < nums.length; l++){
        //                 if(nums[i] +nums[j]+nums[k]+nums[l] == target){
        //                     List<Integer> list = new ArrayList<>();
        //                     list.add(nums[i]);
        //                     list.add(nums[j]);
        //                     list.add(nums[k]);
        //                     list.add(nums[l]);
        //                     Collections.sort(list);
        //                     res.add(new ArrayList<>(list));
        //                 }
        //             }
        //         }
        //     }
        // }
        // return new ArrayList<>(res);

        //Hashing Approach
        // Set<List<Integer>> result = new HashSet<>();
        // for(int i = 0; i < nums.length; i++){
        //     for(int j = i+1; j < nums.length; j++){
        //         Set<Integer> set = new HashSet<>();
        //         for(int k = j+1; k < nums.length; k++){
        //             int fourth = target - (nums[i]+nums[j]+nums[k]);
        //             if(set.contains(fourth)){
        //                 List<Integer> list = new ArrayList<>();
        //                 list.add(nums[i]);
        //                 list.add(nums[j]);
        //                 list.add(nums[k]);
        //                 list.add(fourth);
        //                 Collections.sort(list);
        //                 result.add(new ArrayList<>(list));
        //             }
        //             set.add(nums[k]);
        //         }
        //     }
        // }
        // return new ArrayList<>(result);


        //Optimal (Two Pointers)
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);
        for(int i = 0; i <nums.length; i++){
            if(i > 0 && nums[i] == nums[i-1]) continue;
            for(int j = i+1; j < nums.length; j++){
                if(j > i+1 && nums[j] == nums[j-1]) continue;
                int k = j+1;
                int l = nums.length-1;
                while(k < l){
                    long sum = nums[i];
                    sum += nums[j];
                    sum += nums[k];
                    sum += nums[l];
                    if(sum == target){
                        List<Integer> list = new ArrayList<>(List.of(nums[i], nums[j], nums[k], nums[l]));
                        result.add(list);
                        k++;
                        l--;
                        while(k < l && nums[k] == nums[k-1]){
                            k++;
                        }
                        while(k < l && nums[l] == nums[l+1]){
                            l--;
                        }
                    }
                    else if(sum < target) k++;
                    else l--;                    
                }
            }
        }
        return result;
    }
    public static void sortZeroOneTwo(int[] nums) {
        //Brute Force (using bubble sort TC(O(n^2)))
        // for(int i = 0; i < nums.length-1; i++){
        //     for(int j = 0; j < nums.length-1; j++){
        //         if(nums[j] > nums[j+1]){
        //             int temp = nums[j];
        //             nums[j] = nums[j+1];
        //             nums[j+1] = temp;
        //         }
        //     }
        // }

        //Optimised
        int low = 0;
        int curr = 0;
        int high = nums.length-1;
        while(curr <= high){
            if(nums[curr] == 0){
                int temp = nums[curr];
                nums[curr] = nums[low];
                nums[low] = temp;
                low++;
                curr++;
            }
            else if(nums[curr] == 2){
                int temp = nums[curr];
                nums[curr] = nums[high];
                nums[high] = temp;
                high--;
            }
            else{
                curr++;
            }
        }
    }
    public static int maxSubArray(int[] nums) {
        //Brute Force O(n^3)
        // int max = Integer.MIN_VALUE;
        // for(int i = 0; i < nums.length; i++){
        //     for(int j = i; j < nums.length; j++){
        //         int sum = 0;
        //         for(int k = i; k <= j; k++){
        //             sum += nums[k];
        //         }
        //         max = Math.max(max, sum);
        //     }            
        // }
        // return max;


        // Better Approach(O(n^2)) 
        // int max = Integer.MIN_VALUE;
        // for(int i = 0; i < nums.length; i++){
        //     int sum = 0;
        //     for(int j = i; j < nums.length; j++){
        //         sum += nums[j];
        //         max = Math.max(max, sum);
        //     }            
        // }
        // return max;

        // Optimal- Kadane's Algorithm (O(n))
        int sum = 0;
        int max = Integer.MIN_VALUE;
        for(int i = 0; i < nums.length; i++){
            sum += nums[i];
            if(sum > max){
                max = sum;
            }
            if(sum < 0){
                sum = 0;
            }
        }
        return max;
    }

    public static void nextPermutation(int[] nums) {
        //find the break point
        int idx = -1;
        for(int i = nums.length-2; i >= 0; i--){
            if(nums[i] < nums[i+1]){
                idx = i;
                break;
            }
        }
        //find the closest smallest to i
        for(int i = nums.length-1; i >= idx; i--){
            if(nums[i] > nums[idx]){
                int temp = nums[i];
                nums[i] = nums[idx];
                nums[idx] = temp;
                break;
            }
        }
        //sort the remaining subarray or reverse it
        int i = idx+1;
        int j = nums.length-1;
        while(i < j){
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
            i++;
            j--;
        }
    }

    public static void main(String args[]){
        int nums[] = {1, 1, 5};
        // int matrix[][] = {{1,2,3,4}, {5,6,0,8}, {9,10,11,12}};
        // System.out.println(majorityElement(nums));

        // System.out.println(leaders(nums));

        // int result[] = rearrangeArray(nums);
        // for(int i = 0; i < result.length; i++){
        //     System.out.print(result[i] + " ");
        // }

        // System.out.println(spiralOrder(matrix));

        // System.out.println(pascalTriangleI(6, 2));

        // int ans[] = pascalTriangleII(6);
        // for(int i = 1; i < ans.length; i++){
        //     System.out.print(ans[i]+" ");
        // }

        // List<List<Integer>> ans = pascalTriangleIII(3);
        // System.out.println(ans);

        // rotateMatrix(matrix);
        // for(int i = 0; i < matrix.length; i++){
        //     System.out.print("[");
        //     for(int j = matrix[0].length-1; j >= 0 ; j--){
        //         System.out.print(" " + matrix[i][j] + " ");
        //     }
        //     System.out.println("]");
        // }

        // setZeroes(matrix);
        // for(int i = 0; i < matrix.length; i++){
        //     for(int j = 0; j < matrix[0].length; j++){
        //         System.out.print(matrix[i][j] + " ");
        //     }
        //     System.out.println();
        // }

        // int res[] = twoSum(nums,3);
        // for(int i = 0; i < res.length; i++){
        //     System.out.print(res[i]+" ");
        // }

        // List<List<Integer>> ans = threeSum(nums);
        // System.out.println(ans);

        // List<List<Integer>> ans = fourSum(nums, 5);
        // System.out.println(ans);

        // sortZeroOneTwo(nums);
        // for(int i = 0; i < nums.length; i++){
        //     System.out.print(nums[i]+" ");
        // }

        // System.out.println(maxSubArray(nums));

        nextPermutation(nums);
        for(int i = 0; i < nums.length; i++){
            System.out.print(nums[i]+" ");
        }

        

    }
}