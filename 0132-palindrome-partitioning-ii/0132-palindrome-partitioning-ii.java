class Solution {
    public int minCut(String s) {
        int n= s.length();
        int[][] dp= new int[n][n];
        boolean[][] pal= new boolean[n][n];
        //Initialize with -1;
        for(int i=0; i<n; i++){
            Arrays.fill(dp[i],-1);
        }
        //Precompute palindrome
        for(int i=n-1; i>=0; i--){
            for(int j=i; j<n; j++){
                 if(s.charAt(i) == s.charAt(j)) {
                    if(j-i<= 2) {
                        pal[i][j] = true;
                    }
                    else {
                        pal[i][j] = pal[i+1][j-1];
                    }
                 }
            }
        }
        return solve(s,0,n-1,dp,pal);
    }
    static int solve(String s, int i, int j, int[][] dp, boolean[][] pal){
        //Base Case
        if(i>=j || pal[i][j]){
            return 0;
        }
        //Memoization
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        int min= Integer.MAX_VALUE;
        for(int k=i; k<j; k++){
            if(pal[i][k]){
                int temp= 1+ solve(s,k+1,j,dp,pal);
                min = Math.min(min, temp);
            }
        }
        return dp[i][j]= min;
    }
}