class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;

        long total = 0;
        for (int num : nums) {
            total += num;
        }

        long prefixSum = 0;
        long minDiff = Long.MAX_VALUE;
        int result = 0;

        for (int i = 0; i < n; i++) {
            prefixSum += nums[i];

            long leftAvg = prefixSum / (i + 1);

            int rightCount = n - i - 1;
            long rightAvg = (rightCount == 0) ? 0 : (total - prefixSum) / rightCount;

            long diff = Math.abs(leftAvg - rightAvg);

            if (diff < minDiff) {
                minDiff = diff;
                result = i;
            }
        }

        return result;
    }
}
