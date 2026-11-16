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
        Arrays.sort(nums);                                          
        int count = 0;                                              
        for(int i = 0; i < nums.length; i++){                       
            if(nums[i] > 0){
                break;
            }
            else{
                count++;                                            
            }
        }
        int i = count-1;                                          
        int j = count;
        int k = 0;
        int ans[] = new int[nums.length];
        while(i >= 0 && j < nums.length){                               
            ans[k++] = nums[j++];                                   
            ans[k++] = nums[i--];
        }
        return ans;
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
        //Brute Force        
        List<List<Integer>> result= new ArrayList<>();
        for(int i = 0; i < nums.length-2; i++){
            for(int j = i+1; j < nums.length-1; j++){
                for(int k = j+1;k < nums.length; k++){
                    if(nums[i]+nums[j]+nums[k] == 0){
                        List<Integer> ans = new ArrayList<>();
                        ans.add(nums[i]);
                        ans.add(nums[j]);
                        ans.add(nums[k]);
                        result.add(new ArrayList<>(ans));
                    }
                }
            }
        }
        return result;
    }

    public static void main(String args[]){
        int nums[] = {8, -6, 5, 4};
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
        List<List<Integer>> ans = threeSum(nums);
        System.out.println(ans);


        

    }
}