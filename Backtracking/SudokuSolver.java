class SudokuSolver {
    public void solveSudoku(char[][] board) {
        solve(board);
    }

    public boolean solve(char[][] board) {
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                if (board[row][col] == '.') {
                    for (char d = '1'; d <= '9'; d++) {
                        if (isSafe(row, col, board, d)) {
                            board[row][col] = d;
                            
                            if (solve(board)) return true ;
                            board[row][col] = '.';
                        }
                        
                    }
                    return false;

                } 

            }
        }
        return true;

    }

    public boolean isSafe(int row, int col, char[][] board, char digit) {
        
        int subRow = (row/3)*3;
        int subCol = (col/3)*3;
        for (int i = 0; i < 9; i++) {
            if (board[row][i] == digit) return false;
            if (board[i][col] == digit) return false;
        }

        for (int i = subRow; i < subRow+3; i++) {
            for (int j = subCol; j < subCol+3; j++) {
                if (board[i][j] == digit) return false;
            }
        }

        return true;
    }

    public static void printBoard(char[][] board) {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        SudokuSolver sudoku = new SudokuSolver();
        char[][] board = {
    {'5','3','.','.','7','.','.','.','.'},
    {'6','.','.','1','9','5','.','.','.'},
    {'.','9','8','.','.','.','.','6','.'},
    {'8','.','.','.','6','.','.','.','3'},
    {'4','.','.','8','.','3','.','.','1'},
    {'7','.','.','.','2','.','.','.','6'},
    {'.','6','.','.','.','.','2','8','.'},
    {'.','.','.','4','1','9','.','.','5'},
    {'.','.','.','.','8','.','.','7','9'}
    };
        System.out.println("Before solving:");
        printBoard(board);

        sudoku.solveSudoku(board);

        // System.out.println("\nAfter solving:");
        // printBoard(board);
        

    }
}