import java.util.*;

public class NQueen {
    
    public List<List<String>> solveNQueens(int n) {
        
        List<List<String>> result = new ArrayList<>();
        char[][] board = new char[n][n];
        for (char[] row : board) {
            Arrays.fill(row, '.');
        }
        boolean[] cols = new boolean[n];
        boolean[] diag1 = new boolean[2*n - 1];
        boolean[] diag2 = new boolean[2*n - 1];
        backtrack(0, n, board, cols, diag1, diag2, result);
        
        return result;
    }
    
    public void backtrack(int row,
        int n,
        char[][] board,
        boolean[] cols,
        boolean[] diag1,
        boolean[] diag2,
        List<List<String>> result 
    )  {
        if (row == n) {
            result.add(buildBoard(board));
            return;
        }
        
        for (int col = 0; col < n; col++) {
            if(isSafe(row, col, cols, diag1, diag2, n)) {
                board[row][col] = 'Q';
                cols[col] = true;
                diag1[row + col] = true;
                diag2[row-col + (n-1)] = true;

                System.out.println("Row: " + row);
                for (char[] ch : board) {
                    for (int i = 0; i < n; i++) {
                        System.out.print(ch[i] + " ");
                    }
                    System.out.println();
                }

                System.out.println("-------------");
                
                backtrack(row+1, n, board, cols, diag1, diag2, result);
                
                
                board[row][col] = '.';
                cols[col] = false;
                diag1[row+col] = false;
                diag2[row-col+(n-1)] = false;
            }
        }
    }

    public boolean isSafe(int row, int col,
        boolean[] cols,
        boolean[] diag1,
        boolean[] diag2,
        int n
    ) {
        if(cols[col]) return false;
        int d1 = row + col;
        int d2 = row - col + (n-1);
        if (diag1[d1] || diag2[d2]) return false;
        return true;
    }

    private List<String> buildBoard(char[][] board) {
    
        List<String> list = new ArrayList<>();
        for (char[] row : board) {
            list.add(new String(row));
        }
        return list;
    }

    public static void main(String[] args) {
        NQueen solver = new NQueen();
        int n = 4;
        List<List<String>> result = solver.solveNQueens(n);
        
        System.out.println(result.toString());
    }
}
