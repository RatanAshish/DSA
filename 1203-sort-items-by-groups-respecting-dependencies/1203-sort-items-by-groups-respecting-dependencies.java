class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // 1. Give each ungrouped (-1) item its own unique group ID
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) group[i] = m++;
        }
        // 2. Build adjacency lists and indegree arrays
        List<Integer>[] itemGraph = new ArrayList[n];
        List<Integer>[] groupGraph = new ArrayList[m];
        int[] itemIn = new int[n];
        int[] groupIn = new int[m];
        for (int i = 0; i < n; i++) itemGraph[i] = new ArrayList<>();
        for (int i = 0; i < m; i++) groupGraph[i] = new ArrayList<>();
        for (int curr = 0; curr < n; curr++) {
            for (int prev : beforeItems.get(curr)) {
                itemGraph[prev].add(curr);
                itemIn[curr]++;
                if (group[prev] != group[curr]) {
                    groupGraph[group[prev]].add(group[curr]);
                    groupIn[group[curr]]++;
                }
            }
        }
        // 3. Topologically sort items and groups
        int[] itemOrder = topoSort(itemGraph, itemIn);
        int[] groupOrder = topoSort(groupGraph, groupIn);
        if (itemOrder.length == 0 || groupOrder.length == 0) return new int[0];
        // 4. Bucket sorted items into their groups
        List<Integer>[] grouped = new ArrayList[m];
        for (int i = 0; i < m; i++) grouped[i] = new ArrayList<>();
        for (int item : itemOrder) grouped[group[item]].add(item);
        // 5. Flatten buckets in sorted group order
        int[] res = new int[n];
        int idx = 0;
        for (int g : groupOrder) {
            for (int item : grouped[g]) res[idx++] = item;
        }
        return res;
    }
    private int[] topoSort(List<Integer>[] graph, int[] indegree) {
        int n = graph.length;
        int[] order = new int[n];
        int head = 0, tail = 0;
        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) order[tail++] = i;
        }
        while (head < tail) {
            int curr = order[head++];
            for (int next : graph[curr]) {
                if (--indegree[next] == 0) order[tail++] = next;
            }
        }
        return tail == n ? order : new int[0];
    }
}