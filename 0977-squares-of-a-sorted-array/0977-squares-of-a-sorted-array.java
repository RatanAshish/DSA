class Solution {
    public int[] sortedSquares(int[] nums) {
        int n= nums.length;
        int[] ans= new int[n];
        int start=0;
        int end=n-1;
        int index=n-1;
        while(start<=end){
            int startSquare=nums[start]*nums[start];
            int endSquare=nums[end]*nums[end];
            if(startSquare>endSquare){
                ans[index]=startSquare;
                start++;
            }
            else{
                ans[index]=endSquare;
                end--;
            }
            index--;
        }
        return ans;
    }
}