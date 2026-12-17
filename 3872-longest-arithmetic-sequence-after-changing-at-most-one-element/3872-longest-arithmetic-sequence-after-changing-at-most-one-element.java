class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = 1;
        left[1] = 2;
        int ans = 2;
        for (int i = 2; i < n; i++) {
            if ((long) nums[i] - nums[i - 1] == (long) nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
            ans = Math.max(ans, Math.min(n, left[i] + 1));
        }

        right[n - 1] = 1;
        right[n - 2] = 2;
        for (int i = n - 3; i >= 0; i--) {
            if ((long) nums[i + 1] - nums[i] == (long) nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
            ans = Math.max(ans, Math.min(n, right[i] + 1));
        }

        for (int i = 1; i < n - 1; i++) {
            long gap = (long) nums[i + 1] - nums[i - 1];
            if (gap % 2 == 0) {
                long d = gap / 2;

                int leftLen = 1;
                if (i == 1 || (long) nums[i - 1] - nums[i - 2] == d) {
                    leftLen = left[i - 1];
                }

                int rightLen = 1;
                if (i == n - 2 || (long) nums[i + 2] - nums[i + 1] == d) {
                    rightLen = right[i + 1];
                }

                ans = Math.max(ans, leftLen + 1 + rightLen);
            }
        }

        return ans;
    }
}