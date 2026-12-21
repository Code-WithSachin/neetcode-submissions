class Solution {
    public int recursion(int index, int[]nums, int[]dp, int start){
        if(index < start) return 0;
        if(dp[index] != -1) return dp[index];

        int take = nums[index] + recursion(index-2, nums, dp, start);
        int notTake = recursion(index-1, nums, dp, start);

        return dp[index] = Math.max(take, notTake);
    }
    public int rob(int[] nums) {
        int n = nums.length;
        if (n == 1) return nums[0];
        int [] dp = new int[n+1];
        int [] dp2 = new int[n+1];
        Arrays.fill(dp, -1);
        Arrays.fill(dp2, -1);
        return Math.max(recursion(n-1, nums, dp, 1), recursion(n-2, nums, dp2, 0)); 
    }
}