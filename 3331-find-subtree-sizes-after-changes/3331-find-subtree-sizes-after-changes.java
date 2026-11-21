class Solution {
    public int[] findSubtreeSizes(int[] parent, String s) {
        int n = parent.length;
        List<Integer>[] tree = new ArrayList[n];
        List<Integer>[] newTree = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            tree[i] = new ArrayList<>();
            newTree[i] = new ArrayList<>();
        }
        // Build original tree
        for (int i = 1; i < n; i++) {
            tree[parent[i]].add(i);
        }
        int[] newParent = new int[n];
        int[] last = new int[26];
        int[] previous = new int[n];
        Arrays.fill(last, -1);
        newParent[0] = -1;
        // Iterative DFS on original tree
        int[] stack = new int[2 * n];
        int top = 0;
        stack[top++] = 0;
        while (top > 0) {
            int u = stack[--top];
            if (u < 0) {
                u = -u - 1;
                last[s.charAt(u) - 'a'] = previous[u];
                continue;
            }
            int c = s.charAt(u) - 'a';
            previous[u] = last[c];
            if (previous[u] != -1) {
                newParent[u] = previous[u];
            } else {
                newParent[u] = parent[u];
            }
           last[c] = u;
            stack[top++] = -(u + 1);
            for (int i = tree[u].size() - 1; i >= 0; i--) {
                stack[top++] = tree[u].get(i);
            }
        }
        // Build modified tree
        for (int i = 1; i < n; i++) {
            newTree[newParent[i]].add(i);
        }
        // Get traversal order
        int[] order = new int[n];
        top = 0;
        int size = 0;
        stack[top++] = 0;
        while (top > 0) {
            int u = stack[--top];
            order[size++] = u;
            for (int v : newTree[u]) {
                stack[top++] = v;
            }
        }
        // Calculate subtree sizes
        int[] ans = new int[n];
        Arrays.fill(ans, 1);
        for (int i = size - 1; i > 0; i--) {
            int u = order[i];
            ans[newParent[u]] += ans[u];
        }
        return ans;
    }
}