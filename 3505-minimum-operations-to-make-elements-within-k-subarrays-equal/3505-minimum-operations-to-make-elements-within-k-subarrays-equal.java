class Solution {
    class MyMap {
        TreeMap<Integer, Integer> map = new TreeMap<>();
        int size = 0;
        long sum = 0;
    }

    public long minOperations(int[] nums, int x, int k) {

        int n = nums.length;

        // Step 1: Calculate cost of every window
        long[] cost = getMinOps(nums, x);

        // Step 2: DP
        long INF = Long.MAX_VALUE / 2;
        long[][] dp = new long[n + 1][k + 1];

        for (int i = 0; i <= n; i++) {
            Arrays.fill(dp[i], INF);
            dp[i][0] = 0;
        }

        for (int i = n - 1; i >= 0; i--) {
            for (int j = 1; j <= k; j++) {

                // Option 1: Skip current index
                long skip = dp[i + 1][j];

                // Option 2: Select window starting at i
                long pick = INF;

                if (i + x <= n) {
                    pick = cost[i] + dp[i + x][j - 1];
                }

                dp[i][j] = Math.min(skip, pick);
            }
        }

        return dp[0][k];
    }

    private long[] getMinOps(int[] nums, int x) {

        int n = nums.length;
        long[] cost = new long[n - x + 1];

        MyMap lower = new MyMap();
        MyMap upper = new MyMap();

        for (int i = 0; i < n; i++) {

            // Add current element
            if (lower.map.isEmpty() ||
                nums[i] <= lower.map.lastKey()) {

                lower.map.merge(nums[i], 1, Integer::sum);
                lower.sum += nums[i];
                lower.size++;

            } else {

                upper.map.merge(nums[i], 1, Integer::sum);
                upper.sum += nums[i];
                upper.size++;
            }

            // Remove element outside window
            if (i >= x) {

                int out = nums[i - x];

                if (lower.map.containsKey(out)) {

                    lower.map.merge(out, -1, Integer::sum);

                    if (lower.map.get(out) == 0) {
                        lower.map.remove(out);
                    }

                    lower.sum -= out;
                    lower.size--;

                } else {

                    upper.map.merge(out, -1, Integer::sum);

                    if (upper.map.get(out) == 0) {
                        upper.map.remove(out);
                    }

                    upper.sum -= out;
                    upper.size--;
                }
            }

            // Balance both maps
            if (lower.size < upper.size) {

                int val = upper.map.firstKey();

                upper.map.merge(val, -1, Integer::sum);

                if (upper.map.get(val) == 0) {
                    upper.map.remove(val);
                }

                lower.map.merge(val, 1, Integer::sum);

                upper.sum -= val;
                lower.sum += val;

                upper.size--;
                lower.size++;

            } else if (lower.size - upper.size > 1) {
                int val = lower.map.lastKey();
                lower.map.merge(val, -1, Integer::sum);
                if (lower.map.get(val) == 0) {
                    lower.map.remove(val);
                }
                upper.map.merge(val, 1, Integer::sum);
                lower.sum -= val;
                upper.sum += val;
                lower.size--;
                upper.size++;
            }
            // Calculate window cost
            if (i >= x - 1) {
                int median = lower.map.lastKey();
                long ops =((long) median * lower.size - lower.sum)+ (upper.sum - (long) median * upper.size);
                cost[i - x + 1] = ops;
            }
        }
        return cost;
    }
}