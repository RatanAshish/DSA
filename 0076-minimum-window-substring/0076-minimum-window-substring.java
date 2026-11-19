class Solution {
    public String minWindow(String s, String t) {
        int n=s.length();
        int m= t.length();
        int[] hash= new int[128];
        for(int i=0; i<m; i++){
            hash[t.charAt(i)]++;
        }
        int low=0;
        int count=0;
        int minLen=Integer.MAX_VALUE;
        int sIndex=-1;
        for(int high=0; high<n; high++){
            char ch=s.charAt(high);
            hash[ch]--;
            if(hash[ch] >= 0){
                count++;
            }

            while(count == m){
                int length = high - low + 1;
                if(length < minLen) {
                    minLen = length;
                    sIndex = low;
                }
                char left = s.charAt(low);
                hash[left]++;
                if(hash[left] > 0){
                    count--;
                }
                low++;
            }
        }
        if(minLen == Integer.MAX_VALUE){
            return "";
        } else{
            return s.substring(sIndex, sIndex+minLen);
        }
        
    }
}