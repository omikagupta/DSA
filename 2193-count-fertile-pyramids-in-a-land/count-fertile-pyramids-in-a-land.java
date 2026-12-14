class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        
        // Create a vertically flipped copy of the grid for inverse pyramids
        int[][] reversedGrid = new int[m][n];
        for (int i = 0; i < m; i++) {
            reversedGrid[i] = grid[m - 1 - i];
        }
        
        return count(grid) + count(reversedGrid);
    }
    
    private int count(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] dp = new int[m][n];
        int total = 0;
        
        // Initialize bottom row
        for (int j = 0; j < n; j++) {
            dp[m - 1][j] = grid[m - 1][j];
        }
        
        // Fill DP table from bottom to top
        for (int i = m - 2; i >= 0; i--) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    if (j > 0 && j < n - 1) {
                        dp[i][j] = 1 + Math.min(dp[i + 1][j], 
                                       Math.min(dp[i + 1][j - 1], dp[i + 1][j + 1]));
                    } else {
                        dp[i][j] = 1;
                    }
                    // A pyramid of height h > 1 yields (h - 1) valid pyramidal plots
                    total += dp[i][j] - 1;
                }
            }
        }
        
        return total;
    }
}