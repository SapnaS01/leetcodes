class Solution {

    private static final int UNREACHABLE = -1;

    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] prerequisites = buildPrerequisiteMasks(n, edges);
        int fullMask = (1 << n) - 1;

        int[] dp = new int[1 << n];
        Arrays.fill(dp, UNREACHABLE);
        dp[0] = 0;

        for (int mask = 0; mask < fullMask; mask++) {
            if (dp[mask] == UNREACHABLE) {
                continue;
            }

            int position = Integer.bitCount(mask) + 1;

            for (int remaining = fullMask & ~mask; remaining != 0; remaining &= remaining - 1) {
                int node = Integer.numberOfTrailingZeros(remaining);

                if ((mask & prerequisites[node]) != prerequisites[node]) {
                    continue;
                }

                int nextMask = mask | (1 << node);
                dp[nextMask] = Math.max(dp[nextMask], dp[mask] + score[node] * position);
            }
        }

        return dp[fullMask];
    }

    private int[] buildPrerequisiteMasks(int n, int[][] edges) {
        int[] prerequisites = new int[n];

        for (int[] edge : edges) {
            int from = edge[0];
            int to = edge[1];
            prerequisites[to] |= 1 << from;
        }

        return prerequisites;
    }
}
