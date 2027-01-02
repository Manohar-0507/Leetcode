class Solution {
    public int secondHighest(String s) {
        int l=-1,sc=-1;
        for(char c:s.toCharArray())
        {
            int d=c-'0';
            if(d>9)continue;
            if(d>l)
            {
                sc=l;
                l=d;
            }
            else if(d!=l&&d>sc)
            {
                sc=d;
            }
        }
        return sc;
    }
}