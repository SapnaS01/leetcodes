import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int groupCount = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = groupCount++;
            }
        }
        List<List<Integer>> itemGraph = new ArrayList<>(n);
        for (int i = 0; i < n; i++) itemGraph.add(new ArrayList<>());
        List<List<Integer>> groupGraph = new ArrayList<>(groupCount);
        for (int i = 0; i < groupCount; i++) groupGraph.add(new ArrayList<>());

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[groupCount];

        for (int i = 0; i < n; i++) {
            for (int before : beforeItems.get(i)) {
                itemGraph.get(before).add(i);
                itemIndegree[i]++;

                if (group[before] != group[i]) {
                    groupGraph.get(group[before]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }
        List<Integer> itemOrder = topoSort(itemGraph, itemIndegree, n);
        List<Integer> groupOrder = topoSort(groupGraph, groupIndegree, groupCount);

        if (itemOrder.isEmpty() || groupOrder.isEmpty()) {
            return new int[0];
        }
        List<List<Integer>> itemsByGroup = new ArrayList<>(groupCount);
        for (int i = 0; i < groupCount; i++) itemsByGroup.add(new ArrayList<>());
        for (int item : itemOrder) {
            itemsByGroup.get(group[item]).add(item);
        }
        int[] result = new int[n];
        int idx = 0;
        for (int g : groupOrder) {
            for (int item : itemsByGroup.get(g)) {
                result[idx++] = item;
            }
        }
        return result;
    }

    private List<Integer> topoSort(List<List<Integer>> graph, int[] indegree, int size) {
        Deque<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < size; i++) {
            if (indegree[i] == 0) queue.offer(i);
        }

        List<Integer> order = new ArrayList<>(size);
        while (!queue.isEmpty()) {
            int node = queue.poll();
            order.add(node);
            for (int next : graph.get(node)) {
                if (--indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }
        return order.size() == size ? order : Collections.emptyList();
    }
}
