class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int m=s.length(),n=t.length();
        if(m>n) return false;
        int[] pref=new int[m];
        int j=0;
        for(int i=0; i<m; i++){
            while(j<n && t.charAt(j)!=s.charAt(i)){
                j++;
            }
            if(j<n){
                pref[i]=j;
                j++;
            } else {
                pref[i]=n;
            }
        }
        if(pref[m-1]<n){
            return true;
        }
        int[] suff= new int[m];
        j=n-1;
        for(int i=m-1;i>=0;i--){
            while(j>=0 && t.charAt(j)!=s.charAt(i)){
                j--;
            }
            if(j>=0){
                suff[i]=j;
                j--;
            } else {
                suff[i]=-1;
            }
        }
        for(int i=0; i<m; i++){
            int left;
            if(i==0){
                left=-1;
            } else {
                left=pref[i-1];
            }
            int right;
            if(i==m-1){
                right=n;
            } else {
                right=suff[i+1];
            }
            if(left+1<right) return true;
        }
        return false;
    }
}