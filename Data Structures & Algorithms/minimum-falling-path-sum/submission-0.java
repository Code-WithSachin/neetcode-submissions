class Solution {
    public int findPath(int i, int j, int[][] matrix, int[][] dp){
        if(j < 0 || j >= matrix[0].length) return (int) 1e9;
        if(i == 0) return matrix[i][j];
        if(dp[i][j] != (int) 1e9) return dp[i][j];

        int up = matrix[i][j] + findPath(i - 1, j, matrix, dp);
        int left = matrix[i][j] +  findPath(i - 1, j - 1, matrix, dp);
        int right = matrix[i][j] +  findPath(i - 1, j + 1, matrix, dp);

        return dp[i][j] = Math.min(up, Math.min(left, right));

    }
    public int minFallingPathSum(int[][] matrix) {
        int n = matrix.length, m = matrix[0].length;
        int[][] dp = new int[n][m];
        for(int[] row : dp) Arrays.fill(row, (int) 1e9);

        int ans = (int) 1e9;
        for(int j = 0; j < m; j++){
            ans  = Math.min(ans, findPath(n - 1, j, matrix, dp));
        }

        return ans;
    }
}