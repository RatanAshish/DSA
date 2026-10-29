import java.util.*;

class Solution {
    public List<Boolean> palindromePath(int n, int[][] edges, String s,String[] queries) {
        List<Integer>[] graph = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }
        for (int[] e : edges) {
            graph[e[0]].add(e[1]);
            graph[e[1]].add(e[0]);
        }
        int LOG = 1;
        while ((1 << LOG) <= n) LOG++;
        int[][] up = new int[LOG][n];
        int[] parent = new int[n];
        int[] depth = new int[n];
        int[] tin = new int[n];
        int[] tout = new int[n];
        int[] next = new int[n];
        int[] stack = new int[n];
        int top = 0, timer = 0;
        stack[0] = 0;
        parent[0] = 0;
        tin[0] = ++timer;
        while (top >= 0) {
            int u = stack[top];
            if (next[u] < graph[u].size()) {
                int v = graph[u].get(next[u]++);
                if (v == parent[u]) continue;
                parent[v] = u;
                depth[v] = depth[u] + 1;
                up[0][v] = u;
                tin[v] = ++timer;
                stack[++top] = v;
            } else {
                tout[u] = timer;
                top--;
            }
        }
        for (int k = 1; k < LOG; k++) {
            for (int u = 0; u < n; u++) {
                up[k][u] = up[k - 1][up[k - 1][u]];
            }
        }
        int[] mask = new int[n];
        Fenwick bit = new Fenwick(n);
        for (int i = 0; i < n; i++) {
            mask[i] = 1 << (s.charAt(i) - 'a');
            bit.rangeXor(tin[i], tout[i], mask[i]);
        }
        List<Boolean> ans = new ArrayList<>();
        for (String q : queries) {
            String[] p = q.split(" ");
            if (p[0].equals("update")) {
                int u = Integer.parseInt(p[1]);
                int newMask = 1 << (p[2].charAt(0) - 'a');
                int change = mask[u] ^ newMask;
                if (change != 0) {
                    bit.rangeXor(tin[u], tout[u], change);
                    mask[u] = newMask;
                }
            } else {
                int u = Integer.parseInt(p[1]);
                int v = Integer.parseInt(p[2]);
                int a = lca(u, v, depth, up);
                int pathMask = bit.query(tin[u])
                             ^ bit.query(tin[v])
                             ^ mask[a];
                ans.add(Integer.bitCount(pathMask) <= 1);
            }
        }
        return ans;
    }
    private int lca(int u, int v, int[] depth, int[][] up) {
        if (depth[u] < depth[v]) {
            int t = u;
            u = v;
            v = t;
        }
        int diff = depth[u] - depth[v];
        for (int k = 0; k < up.length; k++) {
            if ((diff & (1 << k)) != 0) {
                u = up[k][u];
            }
        }
        if (u == v) return u;
        for (int k = up.length - 1; k >= 0; k--) {
            if (up[k][u] != up[k][v]) {
                u = up[k][u];
                v = up[k][v];
            }
        }
        return up[0][u];
    }
    static class Fenwick {
        int[] tree;
        Fenwick(int n) {
            tree = new int[n + 2];
        }
        void add(int i, int val) {
            while (i < tree.length) {
                tree[i] ^= val;
                i += i & -i;
            }
        }
        void rangeXor(int l, int r, int val) {
            add(l, val);
            add(r + 1, val);
        }
        int query(int i) {
            int res = 0;
            while (i > 0) {
                res ^= tree[i];
                i -= i & -i;
            }
            return res;
        }
    }
}