class Solution {
    private int[] parent;
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        // 1. Group connected indices
        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }
        // 2. Group characters of each component into a min-heap
        Map<Integer, PriorityQueue<Character>> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int root = find(i);
            map.computeIfAbsent(root, k -> new PriorityQueue<>()).offer(s.charAt(i));
        }
        // 3. Build the smallest string
        StringBuilder sb = new StringBuilder(n);
        for (int i = 0; i < n; i++) {
            int root = find(i);
            sb.append(map.get(root).poll());
        }
        return sb.toString();
    }
    private int find(int x) {
        if (parent[x]!= x) {
            parent[x]= find(parent[x]); // Path compression
        }
        return parent[x];
    }
    private void union(int x, int y) {
        int rootX = find(x);
        int rootY = find(y);
        if (rootX != rootY) {
            parent[rootX] = rootY;
        }
    }
}