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
    public static int upperBound(int mat[], int target, int m){
        int low = 0, high = m-1;
        int ans = m;
        while(low <= high){
            int mid = (low+high)/2;
            if(mat[mid] > target){
                ans = mid;
                high = mid - 1;
            }
            else{
                low = mid + 1;
            }
        }
        return ans;
    }
    public static int blackBox(int matrix[][], int num){
        int count = 0;
        for(int i = 0; i < matrix.length; i++){
            int ub = upperBound(matrix[i], num, matrix[0].length);
            count += ub;
        }
        return count;
    }
    public static int findMedian(int[][] matrix) {
      int low = 0, high = 0;
      int rows = matrix.length;
      int cols = matrix[0].length;
      for(int i = 0; i < rows; i++){
        low = Math.min(low, matrix[i][0]);
        high = Math.max(high, matrix[i][cols-1]);
      }
      int req = (rows*cols)/2;
      while(low <= high){
        int mid = (low+high)/2;
        int smallestEquals = blackBox(matrix, mid);
        if(smallestEquals <= req){
            low = mid + 1;
        }
        else{
            high = mid - 1;
        }
      }
      return low;
    }
    public static void main(String [] args){
        int mat[][] = {{1, 4, 9}, {2, 5, 6}, {3, 7, 8}};
        // System.out.println(rowWithMax1s(mat));
        // System.out.println(searchMatrix(mat, 8));
        // System.out.println(searchMatrixII(mat, 5));
        // System.out.println(findPeakGrid(mat));
        System.out.println(findMedian(mat));

    }
}

