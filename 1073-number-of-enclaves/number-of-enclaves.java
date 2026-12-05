class Solution {

    int m, n;
    int[][] directions = {
        {-1, 0},
        {1, 0},
        {0, -1},
        {0, 1}
    };

    public int numEnclaves(int[][] grid) {

        m = grid.length;
        n = grid[0].length;

        Queue<int[]> queue = new LinkedList<>();

        // Add boundary land cells to the queue
        for (int i = 0; i < m; i++) {

            if (grid[i][0] == 1) {
                queue.offer(new int[]{i, 0});
                grid[i][0] = 0;
            }

            if (grid[i][n - 1] == 1) {
                queue.offer(new int[]{i, n - 1});
                grid[i][n - 1] = 0;
            }
        }

        for (int j = 0; j < n; j++) {

            if (grid[0][j] == 1) {
                queue.offer(new int[]{0, j});
                grid[0][j] = 0;
            }

            if (grid[m - 1][j] == 1) {
                queue.offer(new int[]{m - 1, j});
                grid[m - 1][j] = 0;
            }
        }

        // BFS to remove all boundary-connected land
        while (!queue.isEmpty()) {

            int[] cell = queue.poll();

            int r = cell[0];
            int c = cell[1];

            for (int[] dir : directions) {

                int nr = r + dir[0];
                int nc = c + dir[1];

                if (nr >= 0 && nr < m &&
                    nc >= 0 && nc < n &&
                    grid[nr][nc] == 1) {

                    grid[nr][nc] = 0;
                    queue.offer(new int[]{nr, nc});
                }
            }
        }

        // Count remaining land
        int answer = 0;

        for (int[] row : grid) {
            for (int cell : row) {
                if (cell == 1) {
                    answer++;
                }
            }
        }
        return answer; 
    }
}