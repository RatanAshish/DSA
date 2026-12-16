class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2) return n;
        int[] pref = new int[n];
        int[] suff = new int[n];

        // 1. Left se right: har index par khatam hone wali longest streak
        pref[0] = 1;
        for (int i = 1; i < n; i++) {
            if (nums[i] >= nums[i - 1]) {
                pref[i] = pref[i - 1] + 1;
            } else {
                pref[i] = 1;
            }
        }

        // 2. Right se left: har index se shuru hone wali longest streak
        suff[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                suff[i] = suff[i + 1] + 1;
            } else {
                suff[i] = 1;
            }
        }

        int ans = 1;

        // 3. Har index i ko replace karke dekho
        for (int i = 0; i < n; i++) {
            // Bina replace kiye
            ans = Math.max(ans, pref[i]);

            // Sirf left chain ko 1 badhana
            if (i > 0) {
                ans = Math.max(ans, pref[i - 1] + 1);
            }

            // Sirf right chain ko 1 badhana
            if (i < n - 1) {
                ans = Math.max(ans, suff[i + 1] + 1);
            }

            // Dono sides ko bridge karke jodna
            if (i > 0 && i < n - 1 && nums[i - 1] <= nums[i + 1]) {
                ans = Math.max(ans, pref[i - 1] + 1 + suff[i + 1]);
            }
        }
        return ans;
    }
}