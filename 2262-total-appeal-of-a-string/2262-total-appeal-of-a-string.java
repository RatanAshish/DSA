class Solution {
    public long appealSum(String s) {
        int[] last= new int[26];
        Arrays.fill(last,-1);

        long totalAppeal=0;
        long currentAppeal=0;

        for(int i=0; i<s.length();i++){
            int c= s.charAt(i)-'a';
            currentAppeal+= i-last[c];
            last[c]=i;
            totalAppeal+=currentAppeal;
        }
        return totalAppeal;
    }
}