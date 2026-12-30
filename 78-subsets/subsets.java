class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> l= new ArrayList<>();
        List<Integer> l1= new ArrayList<>();
        backtrack(l,l1,nums,0);
        return l;
        
    }
   void backtrack(List<List<Integer>> l, List<Integer> l1,int[] arr,int start)
    {
        if(l1.size()==arr.length)
        {
            l.add(new ArrayList<>(l1));
            return;
        }
        l.add(new ArrayList<>(l1));
        for(int i=start;i<arr.length;i++)
        {
           
                l1.add(arr[i]);
                backtrack(l,l1,arr,i+1);
                l1.remove(l1.size()-1);
            
        }
    }
}