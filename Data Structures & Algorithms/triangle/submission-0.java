class Solution {
    // public int findPath(int i, int j, List<List<Integer>> triangle, int n, int[][] dp){
    //     if(i == n-1) return triangle.get(i).get(j);
    //     if(dp[i][j] != (int) 1e9) return dp[i][j];

    //     int down = triangle.get(i).get(j) + findPath(i + 1, j, triangle, n, dp);
    //     int rightDia = triangle.get(i).get(j) + findPath(i + 1, j + 1, triangle, n, dp);

    //     return dp[i][j] = Math.min(down, rightDia);
    // }
    public int minimumTotal(List<List<Integer>> triangle) {
        int n = triangle.size();
        int m = triangle.get(n-1).size();
        int[][] dp = new int[n][m];
        // for(int[] row : dp) Arrays.fill(row, (int) 1e9);

        // return findPath(0, 0, triangle, n, dp);


           // 1. Base case: fill the bottom row (n - 1)
        for (int j = 0; j < n; j++) {
            dp[n - 1][j] = triangle.get(n - 1).get(j);
        }

        // 2. Opposite loop direction: bottom-up from row n - 2 to 0
        for (int i = n - 2; i >= 0; i--) {
            for (int j = 0; j <= i; j++) {
                int down = triangle.get(i).get(j) + dp[i + 1][j];
                int diagonal = triangle.get(i).get(j) + dp[i + 1][j + 1];
                dp[i][j] = Math.min(down, diagonal);
            }
        }

        // 3. Answer bubbles up to (0, 0)
        return dp[0][0];
    }
}
