class Solution {
    public final int[] dr = {-1, 1, 0, 0};
    public final int[] dc = {0, 0, -1, 1};

    public int containVirus(int[][] isInfected) {

        int m = isInfected.length;
        int n = isInfected[0].length;

        int totalWalls = 0;

        while (true) {

            boolean[][] visited = new boolean[m][n];

            List<List<Integer>> regions = new ArrayList<>();
            List<Set<Integer>> frontiers = new ArrayList<>();
            List<Integer> wallCounts = new ArrayList<>();

            // Step 1: Find all infected regions
            for (int r = 0; r < m; r++) {
                for (int c = 0; c < n; c++) {

                    if (isInfected[r][c] == 1 &&
                        !visited[r][c]) {

                        List<Integer> cells = new ArrayList<>();
                        Set<Integer> frontier = new HashSet<>();

                        int walls = 0;

                        Stack<Integer> stack = new Stack<>();
                        stack.push(r * n + c);
                        visited[r][c] = true;

                        // DFS
                        while (!stack.isEmpty()) {
                            int current = stack.pop();

                            int row = current / n;
                            int col = current % n;

                            cells.add(current);

                            for (int d = 0; d < 4; d++) {
                                int nr = row + dr[d];
                                int nc = col + dc[d];

                                // Ignore out-of-bound positions
                                if (nr < 0 || nr >= m || nc < 0 || nc >= n) {
                                    continue;
                                }

                                // Uninfected neighbor
                                if (isInfected[nr][nc] == 0) {
                                    frontier.add(nr * n + nc);
                                    walls++;
                                }

                                // Infected neighbor
                                else if (isInfected[nr][nc] == 1 && !visited[nr][nc]) {
                                    visited[nr][nc] = true;
                                    stack.push(nr * n + nc);
                                }
                            }
                        }
                        regions.add(cells);
                        frontiers.add(frontier);
                        wallCounts.add(walls);
                    }
                }
            }

            // Step 2: Find the most dangerous region
            int targetRegion = -1;
            int maxThreats = 0;

            for (int i = 0; i < frontiers.size(); i++) {

                int threats = frontiers.get(i).size();

                if (threats > maxThreats) {
                    maxThreats = threats;
                    targetRegion = i;
                }
            }

            // No region can spread anymore
            if (targetRegion == -1) {
                break;
            }

            // Step 3: Quarantine the selected region
            totalWalls += wallCounts.get(targetRegion);

            for (int cell : regions.get(targetRegion)) {
                int r = cell / n;
                int c = cell % n;
                isInfected[r][c] = -1;
            }

            // Step 4: Spread all other regions
            for (int i = 0; i < regions.size(); i++) {
                if (i == targetRegion) {
                    continue;
                }

                for (int cell : frontiers.get(i)) {
                    int r = cell / n;
                    int c = cell % n;
                    isInfected[r][c] = 1;
                }
            }
        }
        return totalWalls;
    }
}