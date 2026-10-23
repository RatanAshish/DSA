class Solution {
    public int sortPermutation(int[] nums) {
        int n= nums.length;
        int ans=-1;
        for(int i=0; i<n; i++){
           if (i!=nums[i]){
            ans&=nums[i]; //ans= ans & nums[i]
           }
        }
        if(ans<0){
            return 0;
        }
        return ans;
        //or
        //return Math.max(ans,0);
    }
}