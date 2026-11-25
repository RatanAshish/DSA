import java.util.*;

class Solution {

    private static final long MOD1 = 1_000_000_007L;
    private static final long MOD2 = 1_000_000_009L;

    private static final long BASE1 = 911382323L;
    private static final long BASE2 = 972663749L;

    private long[] hash1, hash2;
    private long[] pow1, pow2;

    private int n;

    private void buildHash(int[] nums) {
        n = nums.length;

        hash1 = new long[n + 1];
        hash2 = new long[n + 1];

        pow1 = new long[n + 1];
        pow2 = new long[n + 1];

        pow1[0] = 1;
        pow2[0] = 1;

        for (int i = 0; i < n; i++) {

            pow1[i + 1] = pow1[i] * BASE1 % MOD1;
            pow2[i + 1] = pow2[i] * BASE2 % MOD2;

            hash1[i + 1] =
                (hash1[i] * BASE1 + nums[i]) % MOD1;

            hash2[i + 1] =
                (hash2[i] * BASE2 + nums[i]) % MOD2;
        }
    }

    private long getHash(int left, int right) {

        int len = right - left + 1;

        long h1 = (
            hash1[right + 1]
            - hash1[left] * pow1[len] % MOD1
            + MOD1
        ) % MOD1;

        long h2 = (
            hash2[right + 1]
            - hash2[left] * pow2[len] % MOD2
            + MOD2
        ) % MOD2;

        return (h1 << 32) | h2;
    }

    private boolean check(int len) {

        HashMap<Long, Integer> map = new HashMap<>();

        for (int i = 0; i + len <= n; i++) {

            long hash = getHash(i, i + len - 1);

            map.put(hash, map.getOrDefault(hash, 0) + 1);
        }

        for (int count : map.values()) {

            if (count == 1) {
                return true;
            }
        }

        return false;
    }

    public int smallestUniqueSubarray(int[] nums) {

        buildHash(nums);

        int low = 1;
        int high = n;
        int ans = n;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (check(mid)) {

                ans = mid;
                high = mid - 1;

            } else {

                low = mid + 1;
            }
        }

        return ans;
    }
}