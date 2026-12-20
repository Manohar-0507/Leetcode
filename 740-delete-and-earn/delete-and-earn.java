class Solution {
    public int deleteAndEarn(int[] nums) {
       int max=-1;
       int n=nums.length;
       for(int i=0;i<n;i++)
       {
        max=Math.max(max,nums[i]);
       } 
       int[] points=new int[max+1];
       for(int x:nums)
       points[x]+=x;

      int[] dp= new int[max+1];
      dp[0]=points[0];
      if(max>0)
      dp[1]=Math.max(dp[0],points[1]);
      
      for(int i=2;i<=max;i++)
      {
        dp[i]=Math.max(dp[i-2]+points[i],dp[i-1]);
      }

      return dp[max];
    }
}