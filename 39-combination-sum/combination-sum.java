class Solution {
    public List<List<Integer>> combinationSum(int[] cand, int target) {
        List<List<Integer>> l= new ArrayList<>();
        List<Integer> comb = new ArrayList<>();
        
        backtrack(l,0,0,comb,cand,target);
        return l;
    }
    public void backtrack(List<List<Integer>> l,int start,int sum,List<Integer> comb,int[] cand,int target)
    {
        if(sum==target)
        {
            l.add(new ArrayList<>(comb));
            return;
        }
        if(sum>target)
        return;
        for(int i=start;i<cand.length;i++)// start used to avoid dup
        {
            if(sum+cand[i]<=target){
            comb.add(cand[i]);
           // sum+=cand[i];
            backtrack(l,i,sum+cand[i],comb,cand,target);
            //sum-=cand[i];
            comb.remove(comb.size()-1);
        }}
    }
}