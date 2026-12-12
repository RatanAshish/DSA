class Solution {
    public long maxProduct(int[] nums) {
        int n= nums.length;
        long max1=0;
        long max2=0;
        for(int i=0; i<n; i++){
            long absValue=Math.abs((long)nums[i]);
            if(absValue>max1){
                max2=max1;
                max1=absValue;
            } else if(absValue>max2){
                max2=absValue;
            }
        }
        return max1*max2*100000L;
    }
}