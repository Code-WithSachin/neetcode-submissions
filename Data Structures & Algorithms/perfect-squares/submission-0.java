class Solution {
    public int memo(int ind, int allowed, int[][] dp){
        if(ind == 1) return allowed;
        if(allowed == 0) return 0;
        if(dp[ind][allowed] != -1) return dp[ind][allowed];

        int notPick = memo(ind - 1, allowed, dp);
        int pick = (int) 1e9;
        if(allowed >= ind * ind){
            pick = 1 + memo(ind, allowed - (ind * ind), dp);
        }

        return dp[ind][allowed] = Math.min(pick, notPick);
    }
    public int numSquares(int n) {
        int maxRoot = (int) Math.sqrt(n);
        int[][] dp = new int[maxRoot + 1][n + 1];
        for(int[] row : dp) Arrays.fill(row, -1);
        return memo(maxRoot, n, dp);
    }
}