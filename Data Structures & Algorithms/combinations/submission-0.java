class Solution {
    private void dfs(int i,int[] nums,int k,List<List<Integer>> res , List<Integer> comb){
        //base case
        if(i>=nums.length && comb.size()!=k) return;
        if(comb.size()==k){
            res.add(new ArrayList<>(comb));
            return;
        }
        
        comb.add(nums[i]);
        dfs(i+1,nums,k,res,comb);
        comb.remove(comb.size()-1);
        dfs(i+1,nums,k,res,comb);

        
    }
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> comb = new ArrayList<>();
        int[] nums = new int[n];
        for(int i=0;i<n;i++){
            nums[i] = i+1;
        }
        dfs(0,nums,k,res,comb);
        return res;
    }
}