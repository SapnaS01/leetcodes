class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] P = new long[n + 1];
        long[] C = new long[n + 1];
        for (int i = 0; i < n; i++) {
            P[i + 1] = P[i] + nums[i];
            C[i + 1] = C[i] + cost[i];
        }

        long[] dp = new long[n + 1];
        dp[n] = 0;

        for (int i = n - 1; i >= 0; i--) {
            long best = Long.MAX_VALUE;
            long suffixShift = (long) k * (C[n] - C[i]);

            for (int j = i + 1; j <= n; j++) {
                long segment = P[j] * (C[j] - C[i]);
                best = Math.min(best, dp[j] + segment + suffixShift);
            }
            dp[i] = best;
        }

        return dp[0];
    }
}
