class Solution {
    //dp[i] rpresents min steps from 0 to reach i
    public int jump(int[] nums) {
        int n=nums.length;
        int[] dp= new int[n];
        Arrays.fill(dp,Integer.MAX_VALUE);
        dp[0]=0;
        for(int i=0;i<n;i++)
        {
            int maxdis=Math.min(n-1,i+nums[i]);
            for(int j=i+1;j<=maxdis;j++)
            {
                dp[j]=Math.min(dp[j],1+dp[i]);
            }
        }
        return dp[n-1];
    }
}