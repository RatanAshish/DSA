class Solution {
    public int uniquePaths(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int mod = 1_000_000_007;      
        // dp[i][j][d]
        // d = 0: arrived moving RIGHT (from the left)
        // d = 1: arrived moving DOWN (from the top)
        int[][][] dp = new int[m][n][2];      
        dp[0][0][0] = 1;       
        for (int i = 0; i < m; i++) {
            for (int j= 0; j < n; j++) {
                for (int d=0; d < 2; d++) {
                    int ways = dp[i][j][d];
                    if (ways == 0) continue;                 
                    if (grid[i][j] == 0) {
                        // Empty cell: path splits and continues both right and down
                        if (j + 1 < n) {
                            dp[i][j+1][0] = (dp[i][j+1][0] + ways) % mod;
                        }
                        if (i + 1 < m) {
                            dp[i+1][j][1]=(dp[i+1][j][1]+ways)%mod; 
                        }
                    } else {
                        // Mirror cell: outgoing direction depends entirely on incoming direction 'd'
                        if (d==0) {
                            // Arrived moving RIGHT -> reflects DOWN
                            if (i+1 < m) {
                                dp[i + 1][j][1] = (dp[i + 1][j][1] + ways) % mod;
                            }
                        } else if (d==1) {
                            // Arrived moving DOWN -> reflects RIGHT
                            if (j + 1 < n) {
                                dp[i][j+1][0] = (dp[i][j+1][0] + ways) % mod;
                            }
                        }
                    }
                }
            }
        }     
        // Total ways to reach the bottom-right corner is the sum of both incoming directions
        return (int)(((long) dp[m-1][n-1][0]+dp[m-1][n-1][1])%mod);
    }
}