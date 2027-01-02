class Solution {
    public int longestOnes(int[] nums, int k) {
        int n = nums.length;
        int zeroCount = 0, ans = 0;
        int j = 0;
        for(int i = 0; i < n; i++){
            zeroCount += nums[i] == 0 ? 1 : 0;

            while(zeroCount > k && j <= i){
                zeroCount += nums[j++] == 0 ? -1 : 0;
            }

            ans = Math.max(ans, i - j + 1);
        }

        return ans;
    }
}