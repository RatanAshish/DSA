class Solution {
    public int superEggDrop(int k, int n) {
        int[][] dp= new int[k+1][n+1];
        //Initialize DP
        for(int i=0; i<=k; i++){
            Arrays.fill(dp[i],-1);
        }
        return solve(k,n,dp);
    }
    static int solve(int k, int n, int[][] dp){
        //Base Case
        if(n==0 || n==1) return n;
        if(k==1) return n;
        //Memoization
        if(dp[k][n]!=-1) return dp[k][n];
        int min= Integer.MAX_VALUE;
        //Binary Search Optimization
        int low=1;
        int high=n;
        while(low<=high){
            int mid= low+(high-low)/2;
            int eggBreak=solve(k-1,mid-1,dp);
            int eggNotBreak=solve(k,n-mid,dp);
            int temp= 1+ Math.max(eggBreak,eggNotBreak);
            min= Math.min(min,temp);
            if(eggBreak>eggNotBreak){
                high=mid-1;
            }
            else {
                low=mid+1;
            }
        }
        return dp[k][n]= min;
    }
}