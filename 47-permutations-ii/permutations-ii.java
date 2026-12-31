class Solution {
    List<List<Integer>> ans= new ArrayList<>();
    public List<List<Integer>> permuteUnique(int[] nums) {
        Arrays.sort(nums);
        boolean[] visited = new boolean[nums.length];
        
        solve(nums,new ArrayList<>(),visited);
        return ans;
    }
    void solve(int[] nums,List<Integer>temp, boolean[] visited){
        if (temp.size()== nums.length){
            ans.add(new ArrayList<>(temp));
            return;
        }
        int i=0;
        // for (int i=0;i <nums.length;i++) {
            while(i<nums.length){
           
          if(!visited[i]){
            temp.add(nums[i]);
            visited[i]=true;;
            solve(nums, temp,visited);
            // visited.remove(visited.size()-1);
            visited[i]=false;
            int val=temp.get(temp.size()-1);
            temp.remove(temp.size()-1);
            while(i<nums.length-1&&nums[i]==nums[i+1])
            i++;
          }
            i++;
        }
    }
}