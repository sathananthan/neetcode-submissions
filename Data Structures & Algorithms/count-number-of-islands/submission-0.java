class Solution {
    public int numIslands(char[][] grid) {
        int rows = grid.length;
        System.out.println("r : " + rows);
        
        int cols = grid[0].length;
        System.out.println("c : " + cols);

        int islands = 0;

        // Visit every cell
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {

                // Found new land
                if (grid[r][c] == '1') {

                    islands++;

                    // Visit the entire connected island
                    dfs(grid, r, c);
                }
            }
        }

        return islands;
    }

    private static void dfs(char[][] grid, int r, int c) {

        int rows = grid.length;
        int cols = grid[0].length;

        // Check boundaries and water
        if (r < 0 || c < 0 ||
            r >= rows || c >= cols ||
            grid[r][c] == '0') {
            return;
        }

        // Mark this land as visited
        grid[r][c] = '0';

        // Explore four directions
        dfs(grid, r - 1, c); // Up
        dfs(grid, r + 1, c); // Down
        dfs(grid, r, c - 1); // Left
        dfs(grid, r, c + 1); // Right
    }
}
