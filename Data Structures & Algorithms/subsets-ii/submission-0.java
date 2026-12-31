class Solution {
    private void dfs(int i, int[] nums, List<List<Integer>> res , List<Integer> subset){
        if(i>=nums.length){
            res.add(new ArrayList<>(subset));
            return;
        }

        subset.add(nums[i]);
        dfs(i+1,nums,res,subset);
        subset.remove(subset.size()-1);
        while(i<nums.length-1 && nums[i+1]==nums[i]) i++;
        dfs(i+1,nums,res,subset);
        return;
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> subset = new ArrayList<>();
        Arrays.sort(nums);
        dfs(0,nums,res,subset);
        return res;

    }
}
