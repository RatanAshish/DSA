class Solution {
    public int rob(int[] nums) {
//         int n= nums.length;
//         int[] dp= new int[n+1];
//         // Initialization from base condition
//         dp[0]=0;
//         dp[1]=nums[0];

//         // Choice diagram-> loop
//         for(int i=2; i<=n; i++){
//             int include= nums[i-1] + dp[i-2];
//             int exclude= dp[i-1];
//             dp[i]= Math.max(include,exclude);
//         }
//         return dp[n];
//     }
// }

/// **** Optimal ******//// SC-O(n)-0(1)
int n= nums.length;
int prev2=0;  //dp[0]
int prev1= nums[0]; //dp[1]
 
 for(int i=2; i<=n; i++){
    int include= nums[i-1] + prev2;
    int exclude= prev1;
   int curr= Math.max(include, exclude);

   prev2= prev1;
   prev1=curr;
 }
 return prev1;
    }
}


