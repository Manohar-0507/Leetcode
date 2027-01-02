class Solution {
    public int secondHighest(String s) {
        int l=-1,sc=-1;
        for(char c:s.toCharArray())
        {
            
            if(c-'0'>9)continue;
            if(c-'0'>l)
            {
                sc=l;
                l=c-'0';
            }
            else if(c-'0'!=l&&c-'0'>sc)
            {
                sc=c-'0';
            }
        }
        return sc;
    }
}