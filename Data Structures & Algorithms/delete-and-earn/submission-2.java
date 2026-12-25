class Solution {
    private int f(int ind, int[] points, int[] dp) {
        if (ind == 0) return points[0];
        if (ind < 0) return 0;
        if (dp[ind] != -1) return dp[ind];

        int pick = points[ind] + f(ind - 2, points, dp);
        int notPick = f(ind - 1, points, dp);

        return dp[ind] = Math.max(pick, notPick);
    }

    public int deleteAndEarn(int[] nums) {
        // Step 1: Find the maximum value in nums
        int maxEle = 0;
        for (int num : nums) {
            maxEle = Math.max(maxEle, num);
        }

        // Step 2: Build the points array (size maxEle + 1)
        int[] points = new int[maxEle + 1];
        for (int num : nums) {
            points[num] += num;
        }

        // Step 3: Run standard 1D DP House Robber template on points
        int[] dp = new int[maxEle + 1];
        Arrays.fill(dp, -1);

        return f(maxEle, points, dp);
    }
}