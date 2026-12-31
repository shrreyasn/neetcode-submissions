class Solution {
    private void dfs(int i, List<Integer> subset, List<List<Integer>> result,int n,int[] nums){
        if(i>=n){
            result.add(new ArrayList<>(subset));
            return;
        }
        subset.add(nums[i]);
        dfs(i+1,subset,result,n,nums);
        
        subset.remove(subset.size()-1);
        dfs(i+1,subset,result,n,nums);

        return;
    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> subset = new ArrayList<>();
        int n = nums.length;

        dfs(0,subset,res,n,nums);
        return res;
    }
}
