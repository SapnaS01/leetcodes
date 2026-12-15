class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;
        List<int[]> groups = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (land[i][j] != 1) {
                    continue;
                }

                boolean topEdge = (i == 0) || land[i - 1][j] == 0;
                boolean leftEdge = (j == 0) || land[i][j - 1] == 0;
                if (!topEdge || !leftEdge) {
                    continue;
                }

                int r2 = i;
                int c2 = j;
                while (r2 + 1 < m && land[r2 + 1][j] == 1) {
                    r2++;
                }
                while (c2 + 1 < n && land[i][c2 + 1] == 1) {
                    c2++;
                }

                groups.add(new int[]{i, j, r2, c2});
            }
        }

        return groups.toArray(new int[0][]);
    }
}
