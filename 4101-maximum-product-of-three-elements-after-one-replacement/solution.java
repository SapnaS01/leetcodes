class Solution {
    private static final long M = 100_000L;

    public long maxProduct(int[] nums) {
        int n = nums.length;
        int[] a = nums.clone();
        Arrays.sort(a);

        
        int[] cand = {0, 1, n - 2, n - 1};
        long maxPair = Long.MIN_VALUE;
        long minPair = Long.MAX_VALUE;

        for (int i = 0; i < 4; i++) {
            for (int j = i + 1; j < 4; j++) {
                if (cand[i] == cand[j]) continue; 
                long p = (long) a[cand[i]] * a[cand[j]];
                maxPair = Math.max(maxPair, p);
                minPair = Math.min(minPair, p);
            }
        }

        return Math.max(M * maxPair, -M * minPair);
    }
}
