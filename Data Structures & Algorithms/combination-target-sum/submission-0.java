class Solution {
    int target;
    private void dfs(int i,int left, int[] nums, List<List<Integer>> res , List<Integer> subset , int n){
        if(left==0){
            res.add(new ArrayList<>(subset));
            return;
        }
        if(left<0 || i>=n){
            return;
        }

        subset.add(nums[i]);
        dfs(i,left-nums[i],nums,res,subset,n);
        subset.remove(subset.size()-1);
        dfs(i+1,left,nums,res,subset,n);
    }

    public List<List<Integer>> combinationSum(int[] nums, int target) {
        this.target = target;
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> subset = new ArrayList<>();
        int n = nums.length;
        dfs(0,target,nums,res,subset,n);
        return res;
    }
}
