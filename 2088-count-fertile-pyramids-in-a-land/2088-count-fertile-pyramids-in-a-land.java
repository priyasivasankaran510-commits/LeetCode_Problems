class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] reversed = new int[m][n];

        // Flip grid vertically to count inverse pyramids using the exact same logic
        for (int i = 0; i < m; i++) {
            reversed[i] = grid[m - 1 - i].clone();
        }

        return countNormalPyramids(grid) + countNormalPyramids(reversed);
    }

    private int countNormalPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int total = 0;

        // dp[i][j] = max height of a fertile pyramid whose apex is at (i, j)
        int[][] dp = new int[m][n];
        for (int i = 0; i < m; i++) {
            System.arraycopy(grid[i], 0, dp[i], 0, n);
        }

        // Build bottom-up from the second-to-last row
        for (int i = m - 2; i >= 0; i--) {
            for (int j = 1; j < n - 1; j++) {
                if (dp[i][j] == 1) {
                    dp[i][j] = 1 + Math.min(
                        dp[i + 1][j],
                        Math.min(dp[i + 1][j - 1], dp[i + 1][j + 1])
                    );
                    // A pyramid of height h contributes (h - 1) valid pyramids (height >= 2)
                    total += dp[i][j] - 1;
                }
            }
        }

        return total;
    }
}