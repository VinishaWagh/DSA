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

    public static void backtrack(int idx, List<String> list, List<List<String>> result, String s) {
        if (idx == s.length()) {
            result.add(new ArrayList<>(list));
            return;
        }

        for (int i = idx; i < s.length(); i++) {
            String str = s.substring(idx, i + 1);
            if (isPalindrome(str)) {
                list.add(str);
                backtrack(i + 1, list, result, s);
                list.remove(list.size() - 1);
            }
        }
        return;
    }

    public static boolean isPalindrome(String str) {
        return new StringBuilder(str).reverse().toString().equals(str);
    }

    // ------------ Palindrome Partitioning ends here----------------------

    // ---------------Word Search Starts here--------------------------
    public static boolean exist(char[][] board, String word) {
        int m = board.length;
        int n = board[0].length;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i][j] == word.charAt(0)) {
                    if (backtrack1(i, j, word, 0, board))
                        return true;
                }
            }
        }
        return false;
    }

    public static boolean backtrack1(int row, int col, String word, int idx, char board[][]) {
        if (idx == word.length()) {
            return true;
        }
        if (row < 0 || col < 0 || row >= board.length || col >= board[0].length
                || board[row][col] != word.charAt(idx)) {
            return false;
        }

        board[row][col] = '.';
        if (backtrack1(row + 1, col, word, idx + 1, board))
            return true;
        board[row][col] = word.charAt(idx);
        if (backtrack1(row - 1, col, word, idx + 1, board))
            return true;
        board[row][col] = word.charAt(idx);
        if (backtrack1(row, col + 1, word, idx + 1, board))
            return true;
        board[row][col] = word.charAt(idx);
        if (backtrack1(row, col - 1, word, idx + 1, board))
            return true;
        board[row][col] = word.charAt(idx);

        return false;

    }

    // --------------------Word Search ends here----------------------------

    // -------------------NQueens starts here-----------------------------
    public static List<List<String>> solveNQueens(int n) {
        List<List<String>> result = new ArrayList<>();
        char board[][] = new char[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                board[i][j] = '.';
            }
        }
        backtrack2(0, board, result);
        return result;
    }

    public static void backtrack2(int row, char board[][], List<List<String>> result) {
        if (row == board.length) {
            print(board, result);
            return;
        }

        for (int i = 0; i < board.length; i++) {
            if (isValid(row, i, board)) {
                board[row][i] = 'Q';
                backtrack2(row + 1, board, result);
                board[row][i] = '.';
            }
        }
        return;
    }

    public static boolean isValid(int row, int col, char board[][]) {
        int n = board.length;
        for (int i = 0; i < row; i++) {
            if (board[i][col] == 'Q')
                return false;
        }
        for (int j = 0; j < col; j++) {
            if (board[row][j] == 'Q')
                return false;
        }
        int r = row - 1, c = col - 1;
        while (r >= 0 && c >= 0) {
            if (board[r][c] == 'Q')
                return false;
            r--;
            c--;
        }

        r = row - 1;
        c = col + 1;
        while (r >= 0 && c < n) {
            if (board[r][c] == 'Q')
                return false;
            r--;
            c++;
        }
        return true;
    }

    public static void print(char board[][], List<List<String>> result) {
        List<String> list = new ArrayList<>();
        for (int i = 0; i < board.length; i++) {
            String ans = "";
            for (int j = 0; j < board.length; j++) {
                ans += board[i][j];
            }
            list.add(ans);
        }
        result.add(new ArrayList<>(list));
        return;
    }

    // -------------------------NQueens starts here-------------------------

    // -----------------------Rat in a maze starts here----------------------
    public static List<String> findPath(int[][] grid) {
        int n = grid.length;
        List<String> list = new ArrayList<>();
        if (n == 0 || grid[0][0] == 0 || grid[n - 1][n - 1] == 0)
            return list;
        backtrack3(0, 0, list, new String(), grid);
        return list;
    }

    public static void backtrack3(int row, int col, List<String> list, String ans, int[][] grid) {
        int n = grid.length;
        if (row < 0 || col < 0 || row >= n || col >= n)
            return;
        if (row == n - 1 && col == n - 1) {
            list.add(ans);
            return;
        }
        if (grid[row][col] == 0) {
            return;
        }
        grid[row][col] = 0;
        String str = ans;
        backtrack3(row + 1, col, list, str + 'D', grid);
        backtrack3(row, col + 1, list, str + 'R', grid);
        backtrack3(row - 1, col, list, str + 'U', grid);
        backtrack3(row, col - 1, list, str + 'L', grid);
        grid[row][col] = 1;
        return;
    }
    // -----------------------Rat in a maze ends here--------------------

    // -----------------------M Coloring Problem starts here-------------

    public static boolean graphColoring(int[][] edges, int m, int n) {
        List<List<Integer>> result = toAdjList(n, edges);
        int color[] = new int[n];
        return backtrack(0, result, color, m, n);
    }

    public static List<List<Integer>> toAdjList(int n, int edges[][]) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        return adj;
    }

    public static boolean backtrack(int idx, List<List<Integer>> result, int color[], int m, int n) {
        if (idx == n)
            return true;

        for (int i = 1; i <= m; i++) {
            if (isSafe(idx, i, result, color)) {
                color[idx] = i;
                if (backtrack(idx + 1, result, color, m, n))
                    return true;
                color[idx] = 0;
            }
        }
        return false;
    }

    public static boolean isSafe(int idx, int i, List<List<Integer>> result, int color[]) {
        for (int neighbour : result.get(idx)) {
            if (color[neighbour] == i)
                return false;
        }
        return true;
    }

    // -----------------------M Coloring Problem ends here-------------

    // -----------------------Sudoku Problem starts here-------------
    public static void solveSudoku(char[][] board) {
        solve(board);
        print(board);
    }

    public static boolean solve(char[][] board) {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (board[i][j] == '.') {
                    for (int k = 1; k <= 9; k++) {
                        if (isValid(k, i, j, board)) {
                            board[i][j] = (char) (k + '0');
                            if (solve(board)) {
                                return true;
                            }
                            board[i][j] = '.';
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean isValid(int num, int row, int col, char board[][]) {
        for (int i = 0; i < 9; i++) {
            if (board[row][i] == (char) (num + '0'))
                return false;
        }
        for (int i = 0; i < 9; i++) {
            if (board[i][col] == (char) (num + '0'))
                return false;
        }
        int gridRow = row / 3;
        int gridCol = col / 3;
        int startRow = gridRow * 3;
        int startCol = gridCol * 3;
        for (int i = startRow; i < startRow + 3; i++) {
            for (int j = startCol; j < startCol + 3; j++) {
                if (board[i][j] == (char) (num + '0'))
                    return false;
            }
        }
        return true;
    }

    public static void print(char board[][]) {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                System.out.print(board[i][j]);
            }
            System.out.println();
        }
    }

    // -----------------------Sudoku Problem ends here-------------

    // -----------------------Expression Add Operations starts here-------------

    public static List<String> addOperators(String num, int target) {
        List<String> list = new ArrayList<>();
        backtrack(0, num, target, new String(""), 0, 0, list);
        return list;
    }
    public static void backtrack(int idx, String num, int target, String ans, int eval, int residual, List<String> list){
        if(idx == num.length()){
            if(eval == target){
                list.add(ans);
                return;
            }
        }
        String s = "";
        int n = 0; 
        for(int i = idx; i < num.length(); i++){
            if(i > idx && num.charAt(idx) == '0') return;
            s += num.charAt(i)-'0';
            n = n*10 + (num.charAt(i) - '0');
            if(idx == 0){
                backtrack(i+1, num, target, ans + s, n, n, list);
            }
            else{
                backtrack(i+1, num, target, ans + "+" + s, eval + n, n, list);
                backtrack(i+1, num, target, ans + "-" + s, eval - n, -n, list);
                backtrack(i+1, num, target, ans + "*" + s, eval-residual + (residual*n), residual*n, list);
            }
        }
        return;
    }

    // -----------------------Expression Add Operations ends here-------------

    public static void main(String args[]) {
        // String s = "aabaa";
        // List<List<String>> result = partition(s);
        // System.out.println(result);

        // char board[][] = { {'A', 'B', 'C', 'E'} , {'S' ,'F' ,'C' ,'S'} , {'A', 'D',
        // 'E', 'E'} };
        // String word = "ABCCED";
        // System.out.println(exist(board, word));

        // int n = 4;
        // List<List<String>> result = solveNQueens(n);
        // System.out.println(result);

        // int [][] grid = { {1, 0, 0, 0} , {1, 1, 0, 1}, {1, 1, 0, 0}, {0, 1, 1, 1}};
        // List<String> list = findPath(grid);
        // System.out.println(list);

        // int N = 4 , M = 3;
        // int edges[][] = { {0, 1} , {1, 2} , {2, 3} , {3, 0} , {0, 2} };
        // System.out.println(graphColoring(edges, M, N));

        // char[][] board = {
        //         { '5', '3', '.', '.', '7', '.', '.', '.', '.' },
        //         { '6', '.', '.', '1', '9', '5', '.', '.', '.' },
        //         { '.', '9', '8', '.', '.', '.', '.', '6', '.' },
        //         { '8', '.', '.', '.', '6', '.', '.', '.', '3' },
        //         { '4', '.', '.', '8', '.', '3', '.', '.', '1' },
        //         { '7', '.', '.', '.', '2', '.', '.', '.', '6' },
        //         { '.', '6', '.', '.', '.', '.', '2', '8', '.' },
        //         { '.', '.', '.', '4', '1', '9', '.', '.', '5' },
        //         { '.', '.', '.', '.', '8', '.', '.', '7', '9' }
        // };
        // solveSudoku(board);


        String num = "123";
        int target = 6;
        List<String> list = addOperators(num, target);
        System.out.println(list);
    }
}
