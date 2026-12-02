class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;

        int maxArea = 0;

        // Scan every cell
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {

                if (grid[r][c] == 1) {

                    // Calculate the area of this island
                    int area = dfs(grid, r, c);

                    // Keep the largest area
                    maxArea = Math.max(maxArea, area);
                }
            }
        }

        return maxArea;
    }

    private static int dfs(int[][] grid, int r, int c) {

        int rows = grid.length;
        int cols = grid[0].length;

        // Boundary or water check
        if (r < 0 || c < 0 ||
            r >= rows || c >= cols ||
            grid[r][c] == 0) {
            return 0;
        }

        // Mark as visited
        grid[r][c] = 0;

        // Count this cell + connected land in all 4 directions
        int area = 1;

        area += dfs(grid, r - 1, c); // Up
        area += dfs(grid, r + 1, c); // Down
        area += dfs(grid, r, c - 1); // Left
        area += dfs(grid, r, c + 1); // Right

        return area;
    }
}
