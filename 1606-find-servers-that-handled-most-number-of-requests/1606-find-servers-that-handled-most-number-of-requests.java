class Solution {
    public List<Integer> busiestServers(int k, int[] arrival, int[] load) {
        TreeSet<Integer> available = new TreeSet<>();
        PriorityQueue<int[]> busy = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        int[] count = new int[k];
        // Initially all servers are available
        for (int i = 0; i < k; i++) {
            available.add(i);
        }
        for (int i = 0; i < arrival.length; i++) {
            // Release completed servers
            while (!busy.isEmpty() && busy.peek()[0] <= arrival[i]) {
                int[] server = busy.poll();
                available.add(server[1]);
            }
            // Find the next available server
            Integer server = available.ceiling(i % k);
            if (server == null) {
                server = available.isEmpty() ? null : available.first();
            }
            // All servers are busy
            if (server == null) {
                continue;
            }
            // Assign request
            available.remove(server);
            count[server]++;
            busy.offer(new int[]{
                arrival[i] + load[i],
                server
            });
        }
        // Find maximum requests handled
        int max = 0;
        for (int c : count) {
            max = Math.max(max, c);
        }
        // Collect busiest servers
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < k; i++) {
            if (count[i] == max) {
                ans.add(i);
            }
        }
        return ans;
    }
}