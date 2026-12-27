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
        // for(int[] row : dp) Arrays.fill(row, (int) 1e9);

        // int ans = (int) 1e9;
        // for(int j = 0; j < m; j++){
        //     ans  = Math.min(ans, findPath(n - 1, j, matrix, dp));
        // }

        // return ans;


        // 1. Base Case (i == 0): Copy the first row directly
        for (int j = 0; j < m; j++) {
            dp[0][j] = matrix[0][j];
        }

        // 2. Opposite loop direction: i goes from 1 -> n - 1
        for (int i = 1; i < n; i++) {
            for (int j = 0; j < m; j++) {
                int up = matrix[i][j] + dp[i - 1][j];

                int leftDiag = matrix[i][j];
                if (j > 0) {
                    leftDiag += dp[i - 1][j - 1];
                } else {
                    leftDiag += (int) 1e9;
                }

                int rightDiag = matrix[i][j];
                if (j + 1 < m) {
                    rightDiag += dp[i - 1][j + 1];
                } else {
                    rightDiag += (int) 1e9;
                }

                dp[i][j] = Math.min(up, Math.min(leftDiag, rightDiag));
            }
        }

        // 3. Final Answer: Minimum value in the last row (n - 1)
        int ans = (int) 1e9;
        for (int j = 0; j < m; j++) {
            ans = Math.min(ans, dp[n - 1][j]);
        }

        return ans;
    }
}