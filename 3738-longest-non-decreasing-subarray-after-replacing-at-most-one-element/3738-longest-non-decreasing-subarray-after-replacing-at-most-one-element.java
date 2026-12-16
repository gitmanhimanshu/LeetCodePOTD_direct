class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;

        int[] prefix = new int[n];
        int[] suffix = new int[n];

        // Longest non-decreasing subarray ending at i
        prefix[0] = 1;
        for (int i = 1; i < n; i++) {
            if (nums[i] >= nums[i - 1]) {
                prefix[i] = prefix[i - 1] + 1;
            } else {
                prefix[i] = 1;
            }
        }

        // Longest non-decreasing subarray starting at i
        suffix[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                suffix[i] = suffix[i + 1] + 1;
            } else {
                suffix[i] = 1;
            }
        }

        // Without replacement
        int ans = 1;
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, prefix[i]);
        }

        // Try replacing each element
        for (int i = 0; i < n; i++) {
            int left = (i > 0) ? prefix[i - 1] : 0;
            int right = (i < n - 1) ? suffix[i + 1] : 0;

            // We can choose nums[i] between
            // nums[i-1] and nums[i+1]
            if (i > 0 && i < n - 1 &&
                nums[i - 1] <= nums[i + 1]) {
                ans = Math.max(ans, left + 1 + right);
            } else {
                ans = Math.max(ans, Math.max(left, right) + 1);
            }
        }

        return Math.min(ans, n);
    }
}