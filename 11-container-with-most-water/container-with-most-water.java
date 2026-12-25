class Solution {
    public int maxArea(int[] height) {
        int l=0,r=height.length-1;
       // int n=height.length;
        int maxcap=-1,cap=0;
        while(l<=r)
        {
            int smallLine=Math.min(height[l],height[r]);
            cap=(r-l)*smallLine;
            maxcap=Math.max(cap,maxcap);
            if(height[l]>height[r])r--;
            else
            l++;
        }
        return maxcap;
    }
}