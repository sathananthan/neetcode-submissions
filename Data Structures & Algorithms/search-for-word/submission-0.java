class Solution {
    public boolean exist(char[][] board, String word) {
        int rows = board.length;
        int cols = board[0].length;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                // Find the starting character
                if (board[i][j] == word.charAt(0)) {

                    if (dfs(board, word, i, j, 0)) {
                        return true;
                    }
                }
            }
        }

        return false;
    }

    private static boolean dfs(
            char[][] board,
            String word,
            int row,
            int col,
            int index) {

        // Entire word found
        if (index == word.length()) {
            return true;
        }

        // Check boundaries and character
        if (row < 0 || col < 0 ||
            row >= board.length ||
            col >= board[0].length ||
            board[row][col] != word.charAt(index)) {

            return false;
        }

        // Temporarily mark cell as visited
        char original = board[row][col];
        board[row][col] = '#';

        // Explore four directions
        boolean found =
                dfs(board, word, row - 1, col, index + 1) || // Up
                dfs(board, word, row + 1, col, index + 1) || // Down
                dfs(board, word, row, col - 1, index + 1) || // Left
                dfs(board, word, row, col + 1, index + 1);   // Right

        // Backtrack: restore original character
        board[row][col] = original;

        return found;
    }
}
