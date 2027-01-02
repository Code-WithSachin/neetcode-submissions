class Solution {
    public int minSubarray(int[] nums, int p) {
        int n = nums.length;
        
        // 1. Find the remainder of the entire array
        int totalRem = 0;
        for (int num : nums) {
            totalRem = (totalRem + num % p) % p;
        }
        if (totalRem == 0) return 0;

        // 2. Map stores: (prefixSum % p) -> latest index seen
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, -1); // Handles removing a prefix starting at index 0

        int currRem = 0;
        int ans = n;

        for (int j = 0; j < n; j++) {
            currRem = (currRem + nums[j] % p) % p;
            
            // What previous remainder do we need to subtract?
            int targetRem = (currRem - totalRem + p) % p;

            if (map.containsKey(targetRem)) {
                ans = Math.min(ans, j - map.get(targetRem));
            }

            // Always overwrite with the LATEST index to get the SHORTEST subarray
            map.put(currRem, j);
        }

        // Cannot remove the entire array
        return ans == n ? -1 : ans;
    }
}