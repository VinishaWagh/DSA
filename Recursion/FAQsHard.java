import java.util.ArrayList;
import java.util.List;

public class FAQsHard {

    // Palindrome Partitioning starts here
    public static List<List<String>> partition(String s) {
        List<String> list = new ArrayList<>();
        List<List<String>> result = new ArrayList<>();
        backtrack(0, list, result, s);
        return result;
    }
    public static void backtrack(int idx, List<String> list, List<List<String>> result, String s){
        if(idx == s.length()){
            result.add(new ArrayList<>(list));
            return;
        }

        for(int i = idx; i < s.length(); i++){
            String str = s.substring(idx, i+1);
            if(isPalindrome(str)){
                list.add(str);
                backtrack(i+1, list, result, s);
                list.remove(list.size()-1);
            }
        }
        return;
    }
    public static boolean isPalindrome(String str){
        return new StringBuilder(str).reverse().toString().equals(str);
    }

    // ------------ Palindrome Partitioning ends here----------------------


    // ---------------Word Search Starts here--------------------------
    public static boolean exist(char[][] board, String word) {
        int m = board.length;
        int n = board[0].length;
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(board[i][j] == word.charAt(0)){
                    if(backtrack1(i, j, word, 0, board)) return true;
                }
            }
        }
        return false;
    }
    public static boolean backtrack1(int row, int col, String word, int idx, char board[][]){
        if(idx == word.length()){
            return true;
        }
        if(row < 0 || col < 0 || row >= board.length || col >= board[0].length || board[row][col] != word.charAt(idx)){
            return false;
        }

        board[row][col] = '.';
        if(backtrack1(row+1, col, word, idx+1, board)) return true;
        board[row][col] = word.charAt(idx);
        if(backtrack1(row-1, col, word, idx+1, board)) return true;
        board[row][col] = word.charAt(idx);
        if(backtrack1(row, col+1, word, idx+1, board)) return true;
        board[row][col] = word.charAt(idx);
        if(backtrack1(row, col-1, word, idx+1, board)) return true;
        board[row][col] = word.charAt(idx);

        return false;

    }

    //--------------------Word Search ends here----------------------------


    // -------------------NQueens starts here-----------------------------
    public static List<List<String>> solveNQueens(int n) {
        List<List<String>> result = new ArrayList<>();
        char board[][] = new char[n][n];
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                board[i][j] = '.';
            }
        }
        backtrack2(0, board, result);
        return result;
    }

    public static void backtrack2(int row, char board[][], List<List<String>> result){
        if(row == board.length){
            print(board, result);
            return;
        }

        for(int i = 0; i < board.length; i++){
            if(isValid(row, i, board)){
                board[row][i] = 'Q';
                backtrack2(row+1, board, result);
                board[row][i] = '.';
            }
        }
        return;
    }
    public static boolean isValid(int row, int col, char board[][]){
        int n = board.length;
        for(int i = 0; i < row; i++){
            if(board[i][col] == 'Q') return false;
        }
        for(int j = 0; j < col; j++){
            if(board[row][j] == 'Q') return false;
        }
        int r = row-1, c = col - 1;
        while(r >= 0 && c >= 0){
            if(board[r][c] == 'Q') return false;
            r--;
            c--;
        }

        r = row - 1;
        c = col + 1;
        while(r >= 0 && c < n){
            if(board[r][c] == 'Q') return false;
            r--;
            c++;
        }
        return true;
    }
    public static void print(char board[][], List<List<String>> result){
        List<String> list = new ArrayList<>();
        for(int i = 0; i < board.length; i++){
            String ans = "";
            for(int j = 0; j < board.length; j++){
                ans += board[i][j];
            }
            list.add(ans);
        }
        result.add(new ArrayList<>(list));
        return;
    }

    //-------------------------NQueens starts here-------------------------


    // -----------------------Rat in a maze starts here----------------------
    public static List<String> findPath(int[][] grid) {
        int n = grid.length;
        List<String> list = new ArrayList<>();
        if(n == 0 || grid[0][0] == 0 || grid[n-1][n-1] == 0) return list;
        backtrack3(0, 0, list, new String(), grid);
        return list;
    }
    public static void backtrack3(int row, int col, List<String> list, String ans, int[][]grid){
        int n = grid.length;
        if(row < 0 || col < 0 || row >= n || col >= n) return;
        if(row == n-1 && col == n-1){
            list.add(ans);
            return;
        }
        if(grid[row][col] == 0){
            return;
        }
        grid[row][col] = 0;
        String str = ans;
        backtrack3(row+1, col, list, str+'D', grid);
        backtrack3(row, col+1, list, str+'R', grid);
        backtrack3(row-1, col, list, str+'U', grid);
        backtrack3(row, col-1, list, str+'L', grid);
        grid[row][col] = 1;
        return;
    }
    // -----------------------Rat in a maze ends here--------------------
    public static void main(String args[]){
        // String s = "aabaa";
        // List<List<String>> result = partition(s);
        // System.out.println(result);


        // char board[][] = { {'A', 'B', 'C', 'E'} , {'S' ,'F' ,'C' ,'S'} , {'A', 'D', 'E', 'E'} };
        // String word = "ABCCED";
        // System.out.println(exist(board, word));

        // int n = 4;
        // List<List<String>> result = solveNQueens(n);
        // System.out.println(result);

        int [][] grid = { {1, 0, 0, 0} , {1, 1, 0, 1}, {1, 1, 0, 0}, {0, 1, 1, 1}};
        List<String> list = findPath(grid);
        System.out.println(list);

    }
}
