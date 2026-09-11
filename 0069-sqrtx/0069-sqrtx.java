class Solution {
    public int mySqrt(int x) {
        int s=1;
        int e=x;
        int ans=-1;
        if(x==0){
            return 0;
        }         
        while(s<=e){
            int mid= s+(e-s)/2;
            //mid*mid=x
            if(mid==x/mid){
                return mid;
            }
            else if(mid>x/mid){
                //move to left
                e=mid-1;
            }
            else {
                //mid*mid<x
                //Stand on potential answer
                //Store ans and mmove to right 
                ans=mid;
                s=mid+1;
            }
        }
        return ans;
    }
}