import java.util.*;
public class TwoDArrays {
    public static int rowWithMax1s(int[][] mat) {
        int idx = -1;
        int ans = 0;
        for(int i = 0; i < mat.length; i++){
            int low = 0, high = mat[i].length-1, target = 1;
            int cnt = mat[0].length;
            while(low <= high){
                int mid  = low + (high-low)/2;
                if(mat[i][mid] >= target){
                    cnt = mid;
                    high = mid - 1;
                }
                else{
                    low = mid + 1;
                }
            }
            int count = mat[0].length-cnt;
            if(count > ans){
                idx = i;
                ans = count;
            }
        }
        return idx;
    }
    public static boolean searchMatrix(int[][] mat, int target) {
        int row = mat.length;
        int col = mat[0].length;
        int low = 0, high = row*col-1;
        while(low <= high){
            int mid = (low + high)/2;
            int r = mid/col;
            int c = mid%col;
            if(mat[r][c] == target){
                return true;
            }
            else if(mat[r][c] > target){
                high = mid - 1;
            }
            else{
                low = mid + 1;
            }
        }
        return false;
    }
    public static boolean searchMatrixII(int[][] matrix, int target) {
        //Brute Force (O(n*m))
        //Binary Search (O(nlogm))
        //Optimal Solution (O(n+m))
        int row = 0;
        int col = matrix[0].length-1;
        while( row < matrix.length && col >= 0){
            if(matrix[row][col] == target){
                return true;
            }
            else if (matrix[row][col] > target){
                col--;
            }
            else{
                row++;
            }
        }
        return false;
    }
    public static ArrayList<Integer> findPeakGrid(int[][] mat) {
        // TC - O(nlogm)
        int low = 0, high = mat[0].length-1;
        while(low <= high){
            int mid = low + (high-low)/2;
            int maxi = 0; //for positive elements
            int maxRow = -1;
            for(int i = 0; i < mat.length; i++){
                if(maxi < mat[i][mid]){
                    maxi = mat[i][mid];
                    maxRow = i;
                }
            }
            int left = (mid <= 0) ? -1 : mat[maxRow][mid-1];
            int right = (mid >= 0) ? -1 : mat[maxRow][mid+1];
            if(maxi > left && maxi > right){
                return new ArrayList<>(Arrays.asList(maxRow, mid));
            }
            else if(maxi < left && maxi > right){
                high = mid - 1;
            }
            else{
                low = mid + 1;
            }
        }
        return new ArrayList<>(Arrays.asList(1));
    }
    public static void main(String [] args){
        int mat[][] = {{10, 20, 15}, {21, 30, 14}, {7, 16, 32}};
        // System.out.println(rowWithMax1s(mat));
        // System.out.println(searchMatrix(mat, 8));
        // System.out.println(searchMatrixII(mat, 5));
        System.out.println(findPeakGrid(mat));

    }
}

