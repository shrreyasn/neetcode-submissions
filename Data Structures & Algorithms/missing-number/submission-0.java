class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        //so now we have the range 0 to n
        int x = 0;
        for(int i=0;i<=n;i++){
            x = x ^ i;
        }

        for(int num : nums){
            x = x ^ num;
        }
        return x;
    }
}
