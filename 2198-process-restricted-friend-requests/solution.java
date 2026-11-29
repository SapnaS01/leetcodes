class Solution {

    private int[] parent;
    private int[] rank;

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        initDsu(n);

        boolean[] result = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int rootU = find(requests[i][0]);
            int rootV = find(requests[i][1]);

           
            if (rootU == rootV) {
                result[i] = true;
                continue;
            }

            if (isMergeAllowed(restrictions, rootU, rootV)) {
                union(rootU, rootV);
                result[i] = true;
            }
           
        }
        return result;
    }

    private boolean isMergeAllowed(int[][] restrictions, int rootU, int rootV) {
        for (int[] r : restrictions) {
            int rootX = find(r[0]);
            int rootY = find(r[1]);

            boolean crossesGroups =
                    (rootX == rootU && rootY == rootV) ||
                    (rootX == rootV && rootY == rootU);

            if (crossesGroups) {
                return false;
            }
        }
        return true;
    }

    private void initDsu(int n) {
        parent = new int[n];
        rank = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
    }

    private int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }

    private void union(int rootA, int rootB) {
        if (rank[rootA] < rank[rootB]) {
            parent[rootA] = rootB;
        } else if (rank[rootA] > rank[rootB]) {
            parent[rootB] = rootA;
        } else {
            parent[rootB] = rootA;
            rank[rootA]++;
        }
    }
}
