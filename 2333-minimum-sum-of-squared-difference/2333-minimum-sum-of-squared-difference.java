class Solution {
    public long minSumSquareDiff(int[] nums1, int[] nums2, int k1, int k2) {
        int n = nums1.length;
        long k = (long) k1 + k2;
        int[] diff = new int[n];
        int max = 0;
        for (int i = 0; i < n; i++) {
            diff[i] = Math.abs(nums1[i] - nums2[i]);
            max = Math.max(max, diff[i]);
        }
        if (k >= Arrays.stream(diff).asLongStream().sum()) {
            return 0;
        }
        int[] freq = new int[max + 1];
        for (int d : diff) {
            freq[d]++;
        }
        for (int d = max; d > 0 && k > 0; d--) {
            int count = freq[d];
            if (count == 0) {
                continue;
            }
            long moves = Math.min(k, count);
            freq[d] -= moves;
            freq[d - 1] += moves;
            k -= moves;
        }
        long ans = 0;
        for (int d = 1; d < freq.length; d++) {
            ans += (long) d * d * freq[d];
        }
        return ans;
    }
}