class Solution {

    int[] parent;
    int[] size;

    // Find the root of a person
    int find(int x) {

        if (parent[x] == x) {
            return x;
        }

        return parent[x] = find(parent[x]);
    }

    // Merge two groups
    void union(int x, int y) {

        int rootX = find(x);
        int rootY = find(y);

        if (rootX == rootY) {
            return;
        }

        // Union by size
        if (size[rootX] < size[rootY]) {
            parent[rootX] = rootY;
            size[rootY] += size[rootX];
        } else {
            parent[rootY] = rootX;
            size[rootX] += size[rootY];
        }
    }

    public boolean[] friendRequests(
        int n,
        int[][] restrictions,
        int[][] requests
    ) {

        parent = new int[n];
        size = new int[n];

        // Initially, everyone is in their own group
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        boolean[] ans = new boolean[requests.length];

        // Process every request
        for (int i = 0; i < requests.length; i++) {

            int u = requests[i][0];
            int v = requests[i][1];

            int rootU = find(u);
            int rootV = find(v);

            // Already friends
            if (rootU == rootV) {
                ans[i] = true;
                continue;
            }

            boolean valid = true;

            // Check every restriction
            for (int[] restriction : restrictions) {

                int x = restriction[0];
                int y = restriction[1];

                int rootX = find(x);
                int rootY = find(y);

                // Will this request violate a restriction?
                if ((rootX == rootU && rootY == rootV) ||
                    (rootX == rootV && rootY == rootU)) {

                    valid = false;
                    break;
                }
            }

            // Accept or reject
            if (valid) {

                ans[i] = true;

                union(rootU, rootV);

            } else {

                ans[i] = false;
            }
        }

        return ans;
    }
}