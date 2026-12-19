package backtracking;

public class N_Queen {
	    static int n = 4;
	    static int[][] board = new int[n][n];

	    static boolean isSafe(int row, int col) {

	        // Check column
	        for (int i = 0; i < row; i++) {
	            if (board[i][col] == 1) {
	                return false;
	            }
	        }

	        // Check upper-left diagonal
	        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--) {
	            if (board[i][j] == 1) {
	                return false;
	            }
	        }

	        // Check upper-right diagonal
	        for (int i = row - 1, j = col + 1; i >= 0 && j < n; i--, j++) {
	            if (board[i][j] == 1) {
	                return false;
	            }
	        }

	        return true;
	    }

	    static boolean solve(int row) {

	        if (row == n) {
	            return true;
	        }

	        for (int col = 0; col < n; col++) {

	            if (isSafe(row, col)) {

	                board[row][col] = 1;

	                if (solve(row + 1)) {
	                    return true;
	                }

	                // Backtrack
	                board[row][col] = 0;
	            }
	        }

	        return false;
	    }

	    public static void main(String[] args) {

	        if (solve(0)) {

	            for (int i = 0; i < n; i++) {
	                for (int j = 0; j < n; j++) {

	                    if (board[i][j] == 1) {
	                        System.out.print("Q ");
	                    } else {
	                        System.out.print(". ");
	                    }
	                }
	                System.out.println();
	            }

	        } else {
	            System.out.println("No solution");
	        }
	    }
}
	