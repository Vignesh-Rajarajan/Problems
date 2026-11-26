package patterns.backtracking.nqueens;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * https://leetcode.com/problems/n-queens/
 * https://leetcode.com/problems/n-queens-ii/
 * <p>
 * This is a perfect problem for backtracking - place the queens one by one, and when all possibilities are exhausted,
 * backtrack by removing a queen and placing it elsewhere.
 */
public class NQueens {

    int res;

    public List<List<String>> solveNQueens(int n) {
        if (n == 0) return Collections.emptyList();

        List<List<String>> result = new ArrayList<>();
        char[][] board = new char[n][n];
        for (int i = 0; i < n; i++) {
            Arrays.fill(board[i], '.');
        }

        nQueensHelper(0, n, board, result);

        return result;
    }

    //If you used nQueensHelper(int row, int col, ...):
    //You would check if (row, col) is valid.
    //If yes, place a queen and move to nQueensHelper(row + 1, 0, ...) (the next row).
    //If no, you move to nQueensHelper(row, col + 1, ...) (the next column).
    //This is essentially what your for loop is already doing! By using a loop for the columns and recursion for the rows, you make the code cleaner
    public void nQueensHelper(int row, int n, char[][] board, List<List<String>> result) {

        if (row == board.length) {
            result.add(construct(board));
            return;
        }
        for (int i = 0; i < n; i++) {
            // check if it can be placed in current i(col) of the row and explore possibilities
            if (isValidPlacement(board, row, i)) {
                board[row][i] = 'Q'; // if yes proceed to next row and explore all possibilities
                nQueensHelper(row + 1, n, board, result);
                board[row][i] = '.';
            }

        }

    }

    public boolean isValidPlacement(char[][] board, int row, int col) {
        // 1. Check same column (Upwards)
        for (int i = 0; i < row; i++) {
            if (board[i][col] == 'Q') return false;
        }

        // 2. Check Upper-Left Diagonal
        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j] == 'Q') return false;
        }

        // 3. Check Upper-Right Diagonal
        for (int i = row - 1, j = col + 1; i >= 0 && j < board.length; i--, j++) {
            if (board[i][j] == 'Q') return false;
        }

        return true;
    }

    private List<String> construct(char[][] chess) {
        List<String> path = new ArrayList<>();
        for (char[] chars : chess) {
            path.add(new String(chars));
        }
        return path;
    }

    // this is for the https://leetcode.com/problems/n-queens-ii
    public int totalNQueens(int n) {
        res = 0;
        char[][] board = new char[n][n];

        // Initialize the board
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                board[i][j] = '.';
            }
        }

        backtrack(0, n, board);
        return res;
    }

    private void backtrack(int r, int n, char[][] board) {
        if (r == n) {
            res++;
            return;
        }

        for (int c = 0; c < n; c++) {
            // Using your explicit scanning logic instead of HashSets
            if (isValidPlacement(board, r, c)) {
                board[r][c] = 'Q';       // Place
                backtrack(r + 1, n, board); // Recurse
                board[r][c] = '.';       // Backtrack
            }
        }
    }


}