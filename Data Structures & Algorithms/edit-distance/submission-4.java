class Solution {
    // public int memo(int i, int j, String word1, String word2, int[][] dp) {
    //     // Base cases: if one string finishes, insert/delete all remaining chars of the other
    //     if (i < 0) return j + 1;
    //     if (j < 0) return i + 1;

    //     if (dp[i][j] != -1) return dp[i][j];

    //     // Match: 0 operations needed
    //     if (word1.charAt(i) == word2.charAt(j)) {
    //         return dp[i][j] = memo(i - 1, j - 1, word1, word2, dp);
    //     }

    //     // Mismatch: 1 + min(Insert, Delete, Replace)
    //     int insert = memo(i, j - 1, word1, word2, dp);
    //     int delete = memo(i - 1, j, word1, word2, dp);
    //     int replace = memo(i - 1, j - 1, word1, word2, dp);

    //     return dp[i][j] = 1 + Math.min(insert, Math.min(delete, replace));
    // }

    public int minDistance(String word1, String word2) {
        int n = word1.length(), m = word2.length();
        int[][] dp = new int[n + 1][m + 1];
        // for (int[] row : dp) Arrays.fill(row, -1);

        // return memo(n - 1, m - 1, word1, word2, dp);

        for(int i = 0; i <= n; i++){
            dp[i][0] = i;
        }

        for(int j = 0; j <= m; j++){
            dp[0][j] = j;
        }

        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= m; j++){
                // Match: 0 operations needed
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1];
                }else{
                    // Mismatch: 1 + min(Insert, Delete, Replace)
                    int insert = dp[i][j - 1];
                    int delete = dp[i - 1][j];
                    int replace = dp[i - 1][j - 1];

                    dp[i][j] = 1 + Math.min(insert, Math.min(delete, replace));
                }
            }
        }

        return dp[n][m];
    }
}
