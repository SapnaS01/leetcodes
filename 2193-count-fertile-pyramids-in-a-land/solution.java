class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int total = 0;
        total += count(grid, m, n, false);
        total += count(grid, m, n, true);

        return total;
    }

    private int count(int[][] grid, int m, int n, boolean inverse) {
        int result = 0;
        int[] next = new int[n];
        int[] cur = new int[n];

        int start = inverse ? 0 : m - 1;
        int end = inverse ? m : -1;
        int step = inverse ? 1 : -1;

        for (int r = start; r != end; r += step) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 0) {
                    cur[c] = 0;
                    continue;
                }
                boolean isBoundaryRow = inverse ? r == 0 : r == m - 1;
                if (isBoundaryRow || c == 0 || c == n - 1) {
                    cur[c] = 1;
                } else {
                    cur[c] = 1 + Math.min(next[c - 1], Math.min(next[c], next[c + 1]));
                }
                result += cur[c] - 1;
            }
            int[] tmp = next;
            next = cur;
            cur = tmp;
        }
        return result;
    }
}
