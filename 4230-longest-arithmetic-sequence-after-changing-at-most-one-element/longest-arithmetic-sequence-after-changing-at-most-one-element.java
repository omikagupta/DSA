class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 3) return n;

        // L[i] = length of longest arithmetic subarray ending at i
        int[] L = new int[n];
        L[0] = 1;
        L[1] = 2;
        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                L[i] = L[i - 1] + 1;
            } else {
                L[i] = 2;
            }
        }

        // R[i] = length of longest arithmetic subarray starting at i
        int[] R = new int[n];
        R[n - 1] = 1;
        R[n - 2] = 2;
        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                R[i] = R[i + 1] + 1;
            } else {
                R[i] = 2;
            }
        }

        int maxLen = 0;

        // Try replacing nums[i]
        for (int i = 0; i < n; i++) {
            // 1. Extend only the left arithmetic subarray
            if (i > 0) {
                maxLen = Math.max(maxLen, L[i - 1] + 1);
            }
            // 2. Extend only the right arithmetic subarray
            if (i < n - 1) {
                maxLen = Math.max(maxLen, R[i + 1] + 1);
            }
            // 3. Bridge both sides if their difference is even
            if (i > 0 && i < n - 1) {
                int diff = nums[i + 1] - nums[i - 1];
                if (diff % 2 == 0) {
                    int d = diff / 2;
                    int leftLen = (i >= 2 && nums[i - 1] - nums[i - 2] == d) ? L[i - 1] : 1;
                    int rightLen = (i <= n - 3 && nums[i + 2] - nums[i + 1] == d) ? R[i + 1] : 1;
                    maxLen = Math.max(maxLen, leftLen + 1 + rightLen);
                }
            }
        }

        return maxLen;
    }
}