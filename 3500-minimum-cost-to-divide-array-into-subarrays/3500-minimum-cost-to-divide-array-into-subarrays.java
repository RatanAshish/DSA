class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefNums = new long[n + 1];
        long[] prefCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefNums[i + 1] = prefNums[i] + nums[i];
            prefCost[i + 1] = prefCost[i] + cost[i];
        }

        long totalCost = prefCost[n];
        long[] dp = new long[n + 1];

        // Monotonic deque storing lines y = m*x + b
        long[] m = new long[n + 1];
        long[] b = new long[n + 1];
        int head = 0, tail = 0;

        // Add base line for j = 0: m = 0, b = 0
        m[tail] = 0;
        b[tail] = 0;
        tail++;

        for (int i = 1; i <= n; i++) {
            long x = prefNums[i];

            // Pop from front while the next line gives a smaller/equal value at x
            while (head + 1 < tail && eval(m[head], b[head], x) >= eval(m[head + 1], b[head + 1], x)) {
                head++;
            }

            long bestLine = eval(m[head], b[head], x);
            dp[i] = prefNums[i] * prefCost[i] + (long) k * totalCost + bestLine;

            // New line for j = i
            long newM = -prefCost[i];
            long newB = dp[i] - (long) k * prefCost[i];

            // Pop from back while the middle line is redundant
            while (tail - head >= 2 && isRedundant(m[tail - 2], b[tail - 2], m[tail - 1], b[tail - 1], newM, newB)) {
                tail--;
            }

            m[tail] = newM;
            b[tail] = newB;
            tail++;
        }

        return dp[n];
    }

    private long eval(long m, long b, long x) {
        return m * x + b;
    }

    // Checks if intersection(L1, L3) <= intersection(L1, L2) using double to avoid long overflow
    private boolean isRedundant(long m1, long b1, long m2, long b2, long m3, long b3) {
        return (double) (b3 - b1) * (m1 - m2) <= (double) (b2 - b1) * (m1 - m3);
    }
}