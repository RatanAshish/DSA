class Solution {
    public int maximumSaleItems(int[][] items, int budget) {

        int n = items.length;
        int INF = -1_000_000_000;

        int[] dp = new int[budget + 1];

        Arrays.fill(dp, INF);
        dp[0] = 0;

        for (int i = 0; i < n; i++) {

            int factor = items[i][0];
            int price = items[i][1];

            // Count free items
            int freeCount = 0;

            for (int j = 0; j < n; j++) {

                if (i != j &&
                    items[j][0] % factor == 0) {

                    freeCount++;
                }
            }

            int reward = freeCount + 1;

            // Previous item types ka DP
            int[] next = Arrays.copyOf(dp, budget + 1);

            // Current item ki first purchase + additional purchases
            int[] buy = new int[budget + 1];

            Arrays.fill(buy, INF);

            for (int c = price; c <= budget; c++) {

                // Choice 1: First purchase
                if (dp[c - price] != INF) {

                    buy[c] = dp[c - price] + reward;
                }

                // Choice 2: Additional purchase
                if (buy[c - price] != INF) {

                    buy[c] = Math.max(
                        buy[c],
                        buy[c - price] + 1
                    );
                }

                // Choice 3: Skip or buy
                next[c] = Math.max(
                    next[c],
                    buy[c]
                );
            }

            dp = next;
        }

        int ans = 0;

        for (int c = 0; c <= budget; c++) {
            ans = Math.max(ans, dp[c]);
        }

        return ans;
    }
}