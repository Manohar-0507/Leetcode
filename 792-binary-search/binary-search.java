class Solution {
    public int search(int[] nums, int target) {
        return bs(nums,target,0,nums.length-1);
    }
    int bs(int[] a,int t,int s,int e)
    {
        if(s>e)
        return -1;
        int m=s+(e-s)/2;
        if(a[m]==t)
        return m;
        if(a[m]>t)
        return bs(a,t,s,m-1);
        else
        return bs(a,t,m+1,e);
    }
}