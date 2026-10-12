class Solution{
public int maxSum(List<Integer> nums, int k) {
    long MOD = 1_000_000_007;
    int[] bitCounts = new int[32]; 
    // Step 1: Count occurrences of each bit (0 to 31) across all numbers
    for (int num : nums) {
        for (int i = 0; i < 32; i++) {
            if(((num>>i) & 1)==1){
                bitCounts[i]++;
            }
            // Hint: Check if the i-th bit is set in num
            // If yes, increment bitCounts[i]
        }
    }
    long totalSum = 0;
    // Step 2: Build the k largest numbers
    for (int i = 0; i < k; i++) {
        long currentNum = 0;
        for (int bit = 0; bit < 32; bit++) {
            if(bitCounts[bit]>0){
                currentNum |=(1L<<bit);
                bitCounts[bit]--;
            }
            // Hint: If bitCounts[bit] > 0, set this bit in currentNum
            // and decrement bitCounts[bit]
        }      
        // Step 3: Add square to totalSum
        // Use (currentNum * currentNum) % MOD
        totalSum = (totalSum + (currentNum * currentNum) % MOD) % MOD;
    }
    return (int) totalSum;
}
}