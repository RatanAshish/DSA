class Solution {
    public int lastStoneWeightII(int[] stones) {
        int n= stones.length;
        int range=0;
        //Calculate total sum
        for(int i=0; i<n; i++){
            range= range+ stones[i];
        }
        //Subset sum DP
        boolean dp[][]= new boolean[n+1][range+1];
        for(int i=0; i<=n; i++){
            for(int j=0; j<=range; j++){
                //Base Case
                if(j==0){
                    dp[i][j]= true;
                }
                else if(i==0){
                    dp[i][j]= false;
                }
                //Take/Don't take
                else if(stones[i-1]<=j){
                    dp[i][j]= dp[i-1][j-stones[i-1]] || dp[i-1][j];
                }
                //Don't take 
                else {
                    dp[i][j]=dp[i-1][j];
                }
            }
        }
        //Find smallest possible weight-> (Minimum subset sum difference)
        int min= Integer.MAX_VALUE;
        for(int s1=0; s1<=range/2; s1++){
            if(dp[n][s1]){
                int difference= range-2*s1;
                min= Math.min(min, difference);
            }
        }
        return min;
    }
}