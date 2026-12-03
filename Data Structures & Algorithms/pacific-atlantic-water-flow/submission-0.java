class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int rows = heights.length;
        int cols = heights[0].length;

        boolean[][] pacific = new boolean[rows][cols];
        boolean[][] atlantic = new boolean[rows][cols];

        // Four directions: up, down, left, right
        int[][] directions = {
            {-1, 0},
            {1, 0},
            {0, -1},
            {0, 1}
        };

        // Step 1: DFS from Pacific Ocean borders
        for (int c = 0; c < cols; c++) {
            dfs(heights, 0, c, pacific, directions);
        }

        for (int r = 0; r < rows; r++) {
            dfs(heights, r, 0, pacific, directions);
        }

        // Step 2: DFS from Atlantic Ocean borders
        for (int c = 0; c < cols; c++) {
            dfs(heights, rows - 1, c, atlantic, directions);
        }

        for (int r = 0; r < rows; r++) {
            dfs(heights, r, cols - 1, atlantic, directions);
        }

        // Step 3: Find cells that can reach both oceans
        List<List<Integer>> result = new ArrayList<>();

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {

                if (pacific[r][c] && atlantic[r][c]) {

                    result.add(Arrays.asList(r, c));
                }
            }
        }

        return result;
    }

    private static void dfs(
        int[][] heights,
        int r,
        int c,
        boolean[][] visited,
        int[][] directions
    ) {

        int rows = heights.length;
        int cols = heights[0].length;

        // Already visited
        if (visited[r][c]) {
            return;
        }

        // Mark current cell as visited
        visited[r][c] = true;

        // Explore four directions
        for (int[] dir : directions) {

            int newRow = r + dir[0];
            int newCol = c + dir[1];

            // Check boundaries
            if (newRow < 0 || newCol < 0 ||
                newRow >= rows || newCol >= cols) {
                continue;
            }

            // Reverse water flow:
            // Move only to equal or higher height
            if (heights[newRow][newCol] >= heights[r][c]) {

                dfs(
                    heights,
                    newRow,
                    newCol,
                    visited,
                    directions
                );
            }
        }
    }
}
