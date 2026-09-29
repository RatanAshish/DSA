class Solution {
    public int coinChange(int[] coins, int amount) {
        int n= coins.length;
        int[][] dp= new int[n+1][amount+1];
        for(int i=0; i<=n; i++){
            for(int j=0; j<=amount; j++){
                //Base Case
                if(i==0){
                    if(j==0){
                        dp[i][j]=0;
                    }
                    else {
                        dp[i][j]=Integer.MAX_VALUE - 1;
                    }
                }
                //Take/Don't take
                else if(coins[i-1]<=j){
                    dp[i][j]=Math.min(1 + dp[i][j-coins[i-1]], dp[i-1][j]);
                }
                else {
                    //Don't take
                    dp[i][j]= dp[i-1][j];
                }
            }
        }
        if(dp[n][amount]==Integer.MAX_VALUE -1){
            return -1;
        }
        else {
        return dp[n][amount];
        }
    }
}
