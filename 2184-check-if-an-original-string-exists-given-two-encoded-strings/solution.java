class Solution {
    private static final int OFFSET = 1000;

    private char[] first;
    private char[] second;
    private boolean[][][] failed;

    public boolean possiblyEquals(String s1, String s2) {
        first = s1.toCharArray();
        second = s2.toCharArray();
        failed = new boolean[first.length + 1][second.length + 1][2 * OFFSET];
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == first.length && j == second.length) {
            return diff == 0;
        }
        if (failed[i][j][diff + OFFSET]) {
            return false;
        }

        if (i < first.length && Character.isDigit(first[i])) {
            int num = 0;
            for (int k = i; k < first.length && Character.isDigit(first[k]); k++) {
                num = num * 10 + (first[k] - '0');
                if (dfs(k + 1, j, diff + num)) {
                    return true;
                }
            }
        } else if (j < second.length && Character.isDigit(second[j])) {
            int num = 0;
            for (int k = j; k < second.length && Character.isDigit(second[k]); k++) {
                num = num * 10 + (second[k] - '0');
                if (dfs(i, k + 1, diff - num)) {
                    return true;
                }
            }
        } else if (diff == 0) {
            if (i < first.length && j < second.length
                    && first[i] == second[j]
                    && dfs(i + 1, j + 1, 0)) {
                return true;
            }
        } else if (diff > 0) {
            if (j < second.length && dfs(i, j + 1, diff - 1)) {
                return true;
            }
        } else {
            if (i < first.length && dfs(i + 1, j, diff + 1)) {
                return true;
            }
        }

        failed[i][j][diff + OFFSET] = true;
        return false;
    }
}
