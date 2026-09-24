class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int n= nums.length;
        int totalSum=0;
        //Calculate total sum
        for(int i=0; i<n; i++){
            totalSum= totalSum+nums[i];
        }
        //Target is outside possible range
        if(Math.abs(target)>totalSum){
            return 0;
        }
        //Odd sum cannot be divivded equally
        //(totalSum+target) must be even
        if((totalSum+target)%2!=0){
            return 0;
        }
        //Target Subset sum
        int sum= (totalSum+target)/2;
        return countSubsetSum(nums,sum);
}
    static int countSubsetSum(int[] nums, int sum){
        int n= nums.length;
        int[][] dp= new int[n+1][sum+1];
        for(int i=0; i<=n; i++){
            for(int j=0; j<=sum; j++){
                //Base case
                if(i==0){
                    if(j==0){
                        dp[i][j]=1;
                    }
                    //i=0 and j>0
                    else {
                        dp[i][j]=0;
                    }
                }
                //Take/Don't take
                else if(nums[i-1]<=j){
                    dp[i][j]= dp[i-1][j-nums[i-1]] + dp[i-1][j];
                }
                //Don' take
                else {
                    dp[i][j]= dp[i-1][j];
                }
            }
        }
        return dp[n][sum];
    }
}