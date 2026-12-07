class Solution {
    public int minimumBuckets(String hamsters) {
        final char[] cells = hamsters.toCharArray();
        final int n = cells.length;
        int buckets = 0;

        for (int i = 0; i < n; i++) {
            if (cells[i] != 'H') {
                continue;
            }

            if (i > 0 && cells[i - 1] == 'B') {
                continue;
            }

            if (i + 1 < n && cells[i + 1] == '.') {
                cells[i + 1] = 'B';
                buckets++;
            }
            else if (i > 0 && cells[i - 1] == '.') {
                cells[i - 1] = 'B';
                buckets++;
            }
            else {
                return -1;
            }
        }

        return buckets;
    }
}
