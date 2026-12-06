class Solution {
    public int[][] validArrangement(int[][] pairs) {
        int n = pairs.length;
        Map<Integer, Deque<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> degree = new HashMap<>();

        for (int[] p : pairs) {
            graph.computeIfAbsent(p[0], k -> new ArrayDeque<>()).addLast(p[1]);
            degree.merge(p[0], 1, Integer::sum);
            degree.merge(p[1], -1, Integer::sum);
        }

        int start = pairs[0][0];
        for (Map.Entry<Integer, Integer> e : degree.entrySet()) {
            if (e.getValue() == 1) {
                start = e.getKey();
                break;
            }
        }

        int[][] result = new int[n][];
        int idx = n - 1;
        Deque<Integer> nodeStack = new ArrayDeque<>();
        Deque<Integer> edgeFromStack = new ArrayDeque<>();
        nodeStack.push(start);

        while (!nodeStack.isEmpty()) {
            int node = nodeStack.peek();
            Deque<Integer> neighbors = graph.get(node);
            if (neighbors != null && !neighbors.isEmpty()) {
                int next = neighbors.pollLast();
                nodeStack.push(next);
                edgeFromStack.push(node);
            } else {
                nodeStack.pop();
                if (!edgeFromStack.isEmpty()) {
                    int from = edgeFromStack.pop();
                    result[idx--] = new int[]{from, node};
                }
            }
        }

        return result;
    }
}
