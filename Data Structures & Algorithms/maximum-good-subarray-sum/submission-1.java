class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        int n = nums.length;
        long maxSum = Long.MIN_VALUE;
        HashMap<Integer, Long> map = new HashMap<>();
        long prefSum = 0;

        for(int num : nums){
            long currPrefSumWithI = prefSum + num;
            map.put(num, Math.min(map.getOrDefault(num, Long.MAX_VALUE), prefSum));

            if(map.containsKey(num - k)){
                maxSum = Math.max(maxSum, currPrefSumWithI - map.get(num - k));
            }
            if(map.containsKey(num + k)){
                maxSum = Math.max(maxSum, currPrefSumWithI - map.get(num + k));
            }
            prefSum = currPrefSumWithI;
        }

        return maxSum == Long.MIN_VALUE ? 0 : maxSum;
    }
}
