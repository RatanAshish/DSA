class Solution {
    public int peakIndexInMountainArray(int[] arr) {
        int n= arr.length;
        int start=0;
        int end=n-1;
        int ans=-1;
        while(start<=end){
            int mid=start+(end-start)/2;
            if(arr[mid]<arr[mid+1]){
                //move right
                start=mid+1;
            } else {
                //arr[mid]>=arr[mid+1]
                //assume we find potential answer
                ans=mid;
                //move left
                end=mid-1;
            }
        }
        return ans;
    }
}