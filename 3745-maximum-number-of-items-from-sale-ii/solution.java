class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int[] cnt = new int[n + 1];
        for (int[] it : items) cnt[it[0]]++;

        int[] multiples = new int[n + 1];
        for (int d = 1; d <= n; d++) {
            int s = 0;
            for (int m = d; m <= n; m += d) s += cnt[m];
            multiples[d] = s;
        }

        long[][] arr = new long[n][2];
        long pmin = Long.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            arr[i][0] = items[i][1];
            arr[i][1] = multiples[items[i][0]] - 1;
            pmin = Math.min(pmin, arr[i][0]);
        }

        Arrays.sort(arr, (a, b) -> Long.compare(a[0], b[0]));

        long remain = budget;
        long count = 0;

        for (int i = 0; i < n; i++) {
            long p = arr[i][0];
            long gain = arr[i][1];
            if (p >= 2 * pmin) break;
            if (gain == 0) continue;
            long t = Math.min(gain, remain / p);
            remain -= t * p;
            count += 2 * t;
            if (t < gain) break;
        }

        count += remain / pmin;
        return (int) count;
    }
}
