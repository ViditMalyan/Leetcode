class Solution {
    public int maximalSquare(char[][] matrix) {
        
        int m = matrix.length;
        int n = matrix[0].length;
        int[] dp = new int[n];
        int maxSide = 0;

        for (int i = 0; i < m; i++) {
            int prevDiag = 0;
            for (int j = 0; j < n; j++) {

                // Save the previous row's value
                int temp = dp[j];
                if (matrix[i][j] == '1') {

                    if (j == 0) {
                        dp[j] = 1;
                    } else {
                        dp[j] = 1 + Math.min(
                            dp[j], 
                            Math.min(dp[j - 1], prevDiag)
                        );
                    }
                    maxSide = Math.max(maxSide, dp[j]);

                } else {
                    dp[j] = 0;
                }

                // Update diagonal for the next column
                prevDiag = temp;
            }
        }
        return maxSide * maxSide;
    }
}