

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int nextGroupId = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = nextGroupId++;
            }
        }
        int totalGroups = nextGroupId;

        List<List<Integer>> groupGraph = new ArrayList<>(totalGroups);
        for (int g = 0; g < totalGroups; g++) {
            groupGraph.add(new ArrayList<>());
        }
        int[] groupInDegree = new int[totalGroups];

        List<List<Integer>> itemGraph = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }
        int[] itemInDegree = new int[n];

        for (int curr = 0; curr < n; curr++) {
            int currGroup = group[curr];
            for (int prev : beforeItems.get(curr)) {
                itemGraph.get(prev).add(curr);
                itemInDegree[curr]++;

                int prevGroup = group[prev];
                if (prevGroup != currGroup) {
                    groupGraph.get(prevGroup).add(currGroup);
                    groupInDegree[currGroup]++;
                }
            }
        }

        List<Integer> sortedGroups = topoSort(groupGraph, groupInDegree, totalGroups);
        if (sortedGroups.size() < totalGroups) {
            return new int[0];
        }

        List<Integer> sortedItems = topoSort(itemGraph, itemInDegree, n);
        if (sortedItems.size() < n) {
            return new int[0];
        }

        Map<Integer, List<Integer>> itemsByGroup = new HashMap<>();
        for (int item : sortedItems) {
            itemsByGroup.computeIfAbsent(group[item], k -> new ArrayList<>()).add(item);
        }

        int[] result = new int[n];
        int idx = 0;
        for (int g : sortedGroups) {
            List<Integer> items = itemsByGroup.get(g);
            if (items != null) {
                for (int item : items) {
                    result[idx++] = item;
                }
            }
        }
        return result;
    }

    private List<Integer> topoSort(List<List<Integer>> graph, int[] inDegree, int count) {
        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < count; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>(count);
        while (!queue.isEmpty()) {
            int node = queue.poll();
            order.add(node);
            for (int neighbor : graph.get(node)) {
                if (--inDegree[neighbor] == 0) {
                    queue.offer(neighbor);
                }
            }
        }
        return order;
    }
}
