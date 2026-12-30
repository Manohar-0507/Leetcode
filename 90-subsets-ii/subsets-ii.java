class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> l= new ArrayList<>();
        List<Integer> l1= new ArrayList<>();
        // l.add(l1);
        Arrays.sort(nums);
        backtrack(l,l1,nums,0);
        return l;
    }
    void backtrack(List<List<Integer>> l,List<Integer> l1,int[] nums,int start)
    {
        if(start==nums.length)
        {
            if(!l.contains(l1))
            l.add(new ArrayList<>(l1));
            return;
        }
        if(!l.contains(l1))
        // {System.out.println(l1+" "+l);
        l.add(new ArrayList<>(l1));

        for(int i=start;i<nums.length;i++)
        {
            l1.add(nums[i]);
            backtrack(l,l1,nums,i+1);
            l1.remove(l1.size()-1);
        }
        
    }
}