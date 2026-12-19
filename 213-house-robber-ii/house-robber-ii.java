class Solution {
    // Done based on hints
    public int rob(int[] nums) {
        int n=nums.length;
        int[] dp=new int[n];
        dp[0]=nums[0];
        if(n>1)
        dp[1]=Math.max(dp[0],nums[1]);
        for(int i=2;i<n-1;i++)
        {
            dp[i]=Math.max(dp[i-2]+nums[i],dp[i-1]);
        }
        int max1;
        if(n>1)
         max1=dp[n-2];
         else
         max1=dp[n-1];
        dp=new int[n];

        if(n>1)
        dp[1]=nums[1];
        if(n>2){
        dp[2]=Math.max(dp[1],nums[2]);
        }
        for(int i=3;i<n;i++)
        {
            dp[i]=Math.max(dp[i-2]+nums[i],dp[i-1]);
        }
        int max2=dp[n-1];
        return Math.max(max1,max2);
    }
}