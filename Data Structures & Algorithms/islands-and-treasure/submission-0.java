class Solution {

    private static final int INF = Integer.MAX_VALUE;

    public void islandsAndTreasure(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        LinkedList<int[]> queue = new LinkedList<>();

        // Step 1: Add all treasure cells to the queue
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 0) {
                    queue.offer(new int[]{i, j});
                }
            }
        }

        // Four directions: up, down, left, right
        int[][] directions = {
            {-1, 0},
            {1, 0},
            {0, -1},
            {0, 1}
        };

        // Step 2: Multi-source BFS
        while (!queue.isEmpty()) {

            int[] current = queue.poll();

            int row = current[0];
            int col = current[1];

            for (int[] dir : directions) {

                int newRow = row + dir[0];
                int newCol = col + dir[1];

                // Check boundaries
                if (newRow < 0 || newCol < 0 ||
                    newRow >= m || newCol >= n) {
                    continue;
                }

                // Visit only unvisited land cells
                if (grid[newRow][newCol] != INF) {
                    continue;
                }

                // Update distance
                grid[newRow][newCol] = grid[row][col] + 1;

                // Add updated cell to queue
                queue.offer(new int[]{newRow, newCol});
            }
        }
    
    }
}
