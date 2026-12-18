class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<Integer> l = new ArrayList<>();
        List<List<Integer>> ans= new ArrayList<>();
        backtrack(l,ans,0,1,k,n);
        return ans;
    }
    public void  backtrack( List<Integer> l, List<List<Integer>> ans,int sum,int start,int k, int n)
    {
        if(l.size()==k)
        {
            if(sum==n)
            {
                ans.add(new ArrayList<>(l));
            }
            return;
        }
        
        for(int i=start;i<=9;i++)
        {
            if(sum+i>n)
            break;
            
            // sum+=i;
            l.add(i);
            backtrack(l,ans,sum+i,i+1,k,n);
            // sum-=i;
            l.remove(l.size()-1);
        }

    }
}