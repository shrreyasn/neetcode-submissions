class Solution {
    private void dfs(HashSet<Integer> index , List<List<Integer>> res, int[] nums, List<Integer> perm){
        //base case
        if(index.isEmpty()){
            //this means there are no indices left to add.
            res.add(new ArrayList<>(perm));
            return;
        }

        for(int j=0;j<nums.length;j++){
            if(!index.contains(j)) continue;

            perm.add(nums[j]);
            index.remove(j);
            dfs(index,res,nums,perm);
            index.add(j);
            perm.remove(perm.size()-1);
        }
        

    }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> perm = new ArrayList<>();
        HashSet<Integer> index = new HashSet<>();
        for(int i=0;i<nums.length;i++){
            index.add(i);
        }

        dfs(index,res,nums,perm);
        return res;
    }
}
