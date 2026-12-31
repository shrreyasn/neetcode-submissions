class Solution {
    private void dfs(int i, int left , int[] nums, List<List<Integer>> res, List<Integer> subset){
        if(left==0){
            res.add(new ArrayList<>(subset));
            return;
        }
        if(left<0 || i>=nums.length){
            return;
        }

        subset.add(nums[i]);
        dfs(i+1,left-nums[i],nums,res,subset);

        subset.remove(subset.size()-1);
        while(i<nums.length-1 && nums[i+1]==nums[i]) i++;
        dfs(i+1,left,nums,res,subset);
        return;

    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> subset = new ArrayList<>();
        Arrays.sort(candidates);
        dfs(0,target,candidates,result,subset);
        return result;
    }
}
