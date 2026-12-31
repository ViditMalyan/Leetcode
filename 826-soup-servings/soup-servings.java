class Solution {
    
    public double[][] dp;
    public double soupServings(int n) {

        // For large n, probability is practically 1
        if (n >= 4800) {
            return 1.0;
        }

        // Convert mL into units of 25 mL
        int m = (n + 24) / 25;
        dp = new double[m + 1][m + 1];
        for (double[] row : dp) {
            Arrays.fill(row, -1.0);
        }
        return solve(m, m);
    }

    public double solve(int a, int b) {

        // Both soups become empty together
        if (a <= 0 && b <= 0) {
            return 0.5;
        }

        // A becomes empty first
        if (a <= 0) {
            return 1.0;
        }

        // B becomes empty first
        if (b <= 0) {
            return 0.0;
        }

        // Already calculated
        if (dp[a][b] != -1.0) {
            return dp[a][b];
        }

        double result = (solve(a - 4, b) + 
        solve(a - 3, b - 1) + 
        solve(a - 2, b - 2) + 
        solve(a - 1, b - 3)) / 4.0;
        
        dp[a][b] = result;
        return result; 
    }
}