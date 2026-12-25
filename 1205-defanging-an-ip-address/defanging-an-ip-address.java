class Solution {
    public String defangIPaddr(String add) {
         StringBuilder sb= new StringBuilder();
        for(char c:add.toCharArray())
        {
            if(c=='.')
            {
                sb.append("[.]");
                continue;
            }
            sb.append(c);
        }
        return sb.toString();
    }
}