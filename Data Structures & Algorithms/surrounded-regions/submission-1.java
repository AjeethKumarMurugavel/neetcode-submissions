class Solution {
    public void solve(char[][] board) {
        int rows = board.length;
        int cols = board[0].length;

        for(int i=0; i<rows; i++) {
            for(int j=0; j<cols; j++) {
                if(i != 0 && i != rows-1 && j != 0 && j != cols-1) {
                    continue;
                }
                capture(i, j, board);
            }
        }

        for(int i=0; i<rows; i++) {
            for(int j=0; j<cols; j++) {
                if(board[i][j] == 'O') {
                    board[i][j] = 'X';
                }
                if(board[i][j] == 'T') {
                    board[i][j] = 'O';
                }
            }
        }

    }

    public void capture(int row, int col, char[][] board) {
        if(row < 0 || row >= board.length || col < 0 || col >= board[0].length || board[row][col] != 'O') {
            return;
        }
        board[row][col] = 'T';
        capture(row+1, col, board);
        capture(row-1, col, board);
        capture(row, col+1, board);
        capture(row, col-1, board);
    }
}
