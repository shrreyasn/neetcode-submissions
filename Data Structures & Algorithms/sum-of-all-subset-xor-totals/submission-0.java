class Solution {
    private void dfs(int i,List<Integer> xorValues,List<Integer> subset,int[] nums, int n){
        if(i>=n){
            if(subset.size()==0){
                return;
            }
            else{
                int x = subset.get(0);
                for(int j=1;j<subset.size();j++){
                    x = x ^ subset.get(j);
                }
                xorValues.add(x);
                return;
            }
        }

        subset.add(nums[i]);
        dfs(i+1,xorValues,subset,nums,n);
        subset.remove(subset.size()-1);
        dfs(i+1,xorValues,subset,nums,n);
        return;

    }
    public int subsetXORSum(int[] nums) {
        List<Integer> xorValues = new ArrayList<>();
        List<Integer> subset = new ArrayList<>(); //stores the subseet we are currently 

        int n = nums.length;

        dfs(0,xorValues,subset,nums,n);
        int sum = 0;
        for(int i=0;i<xorValues.size();i++){
            sum+=xorValues.get(i);
        }
        return sum;

    }
}