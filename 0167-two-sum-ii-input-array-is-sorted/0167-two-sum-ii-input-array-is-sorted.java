class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int n= numbers.length;
        int start=0;
        int end=n-1;
        int index=n-1;
        while(start<end){
            int currSum=numbers[start]+numbers[end];
            if(currSum==target){
                return new int[] {start+1,end+1};
            }
            else if(currSum<target){
                start++;
            }
            else {
                end--;
            }
        }
        return new int[] {start+1,end+1};
    }
}