class Solution {
    public boolean isScramble(String s1, String s2) {
        HashMap<String, Boolean> dp= new HashMap<>();
        return solve(s1,s2,dp);
    }
    static boolean solve(String s1, String s2, HashMap<String,Boolean> dp){
        //Base Case
        if(s1.equals(s2)) return true;
        if(s1.length()!=s2.length()) return false;

        int n= s1.length();
        //Memoization
        String key= s1 + " "+ s2;
        if(dp.containsKey(key)) return dp.get(key);
        boolean boolFlag= false; // for now assume both strings are false
        
        //Partition
        for(int k=1; k<=n-1; k++){
            //Case I-- With swap
            boolean case1=solve(s1.substring(0,k),s2.substring(n-k,n),dp) && solve(s1.substring(k,n),s2.substring(0,n-k),dp);
            //CaseII-- Without swap
            boolean case2=solve(s1.substring(0,k),s2.substring(0,k),dp) && solve(s1.substring(k,n),s2.substring(k,n),dp);
            if(case1 || case2){
                boolFlag= true;
                break;
            }
        }
        dp.put(key,boolFlag);
        return boolFlag;
    }
}