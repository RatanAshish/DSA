class Solution {
    public int minOperations(int[] nums) {
        int n = nums.length;
        if (n == 1) return 0;
        
        int z = -1;
        // Find the index of 0
        for (int i = 0; i < n; i++) {
            if (nums[i] == 0) {
                z = i;
                break;
            }
        }
        
        // Check if it's cyclically increasing
        boolean isInc = true;
        for (int i = 0; i < n; i++) {
            if (nums[(z + i) % n] != i) {
                isInc = false;
                break;
            }
        }
        
        if (isInc) {
            // Either rotate left z times, or reverse + rotate + reverse
            return z == 0 ? 0 : Math.min(z, n - z + 2);
        }
        
        // Check if it's cyclically decreasing
        boolean isDec = true;
        for (int i = 1; i < n; i++) {
            if (nums[(z + i) % n] != n - i) {
                isDec = false;
                break;
            }
        }
        
        if (isDec) {
            // Either reverse first, or rotate first then reverse
            return Math.min(n - z, z + 2);
        }
        
        // If neither, it's impossible to sort
        return -1;
    }
}