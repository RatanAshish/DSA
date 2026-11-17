class Solution {
    public int numberOfSubstrings(String s) {
        int n= s.length();
        int[] hash= {-1,-1,-1};
        int count=0;
        for(int r=0; r<n; r++){
            hash[s.charAt(r)-'a']=r;
            if(hash[0]!=-1 && hash[1]!=-1 && hash[2]!=-1){
                count= count+1+Math.min(hash[0],Math.min(hash[1],hash[2]));
            }
        }
        return count;
    }
}