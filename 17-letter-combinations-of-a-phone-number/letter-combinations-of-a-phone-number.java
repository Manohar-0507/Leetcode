class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> l= new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        // List<String> /list= new ArrayList<>();
        String[] key={"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
        
        backtrack(l,sb,key,0,0,digits);
        return l;
    }
    void backtrack(List<String> l,StringBuilder sb,String[] key,int digitNum,int start,String digits){
        if(sb.length()==digits.length())
        {
            l.add(sb.toString());
            return;
        }
        if(digitNum>digits.length()-1)return;
        String s=key[digits.charAt(digitNum)-'0'];
        for(int i=0;i<s.length();i++)
        {
            // String s=key[digits.charAt(i)-'0'];
            // System.out.println(s);
           
            sb.append(s.charAt(i));
            backtrack(l,sb,key,digitNum+1,i+1,digits);
            sb.deleteCharAt(sb.length()-1);
            
        }

    }
    
}