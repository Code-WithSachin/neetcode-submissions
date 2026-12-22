class Solution {
    private boolean f(int ind, int target, int[] nums, int[][] dp) {
        if (target == 0) return true;
        if (ind == 0) return nums[0] == target;
        if (dp[ind][target] != -1) return dp[ind][target] == 1;

        boolean notPick = f(ind - 1, target, nums, dp);
        boolean pick = false;
        if (nums[ind] <= target) {
            pick = f(ind - 1, target - nums[ind], nums, dp);
        }

        boolean ans = pick || notPick;
        dp[ind][target] = ans ? 1 : 0;
        return ans;
    }

    public boolean canPartition(int[] nums) {
        int n = nums.length;
        int totalSum = 0;
        for (int num : nums) totalSum += num;

        if (totalSum % 2 != 0) return false;

        int target = totalSum / 2;
        int[][] dp = new int[n][target + 1];
        for (int[] row : dp) Arrays.fill(row, -1);

        return f(n - 1, target, nums, dp);
    }
}