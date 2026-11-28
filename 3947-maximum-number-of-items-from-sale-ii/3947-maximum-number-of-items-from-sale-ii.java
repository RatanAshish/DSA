class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int[] freq = new int[n + 1];
        int minPrice = Integer.MAX_VALUE;
        // Step 1: Find minimum price and count factors
        for (int[] item : items) {
            freq[item[0]]++;
            minPrice = Math.min(minPrice, item[1]);
        }
        // Step 2: Count free-item opportunities for each factor
        int[] gain = new int[n + 1];
        for (int factor = 1; factor <= n; factor++) {
            if (freq[factor] == 0) continue;
            int count = 0;
            for (int multiple = factor; multiple <= n; multiple += factor) {
                count += freq[multiple];
            }
            gain[factor] = count - 1; // exclude self (i != j)
        }
        // Step 3: Sort items by price ascending
        Arrays.sort(items, (a, b) -> Integer.compare(a[1], b[1]));
        long remaining = budget;
        long totalItems = 0;
        // Step 4: Greedily buy boosted copies (2 items per purchase)
        for (int[] item : items) {
            int factor = item[0];
            int price = item[1];
            if (price >= 2L * minPrice) break;
            if (gain[factor] == 0) continue;
            long canBuy = Math.min(gain[factor], remaining / price);
            totalItems += 2 * canBuy;
            remaining -= canBuy * price;
            if (remaining < price) break;
        }
        // Step 5: Spend remaining budget on the cheapest item (1 item per purchase)
        totalItems += remaining / minPrice;
        return (int)totalItems;
    }
}