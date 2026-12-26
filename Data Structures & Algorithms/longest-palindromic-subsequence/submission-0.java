class Solution {
    public int memo(int ind1, int ind2, String s1, int[][] dp){
        if(ind1 > ind2) return 0;
        if(ind1 == ind2) return 1;
        if(dp[ind1][ind2] != -1) return dp[ind1][ind2];

        if(s1.charAt(ind1) == s1.charAt(ind2)){
            return dp[ind1][ind2] = 2 + memo(ind1 + 1, ind2 - 1, s1, dp);
        }

        return dp[ind1][ind2] = Math.max(memo(ind1 + 1, ind2, s1, dp), memo(ind1, ind2 - 1, s1, dp));
    }
    public int longestPalindromeSubseq(String s) {
        int n = s.length();

        int[][] dp = new int[n][n];
        for(int[] row : dp) Arrays.fill(row, -1);
        return memo(0, n - 1, s, dp);

    }
}