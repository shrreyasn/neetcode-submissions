class Solution {
    public int removeDuplicates(int[] nums) {
        int n = nums.length;
        int duplicate_counter = 0;
        int actual_index = 1;
        for(int i=1;i<n;i++){
            if(nums[i]==nums[i-1]){
                //this implies it being a duplicate
                duplicate_counter++;

            }
            else{
                nums[actual_index] = nums[i];
                actual_index++;
            }
        }

        return n - duplicate_counter;
    }
}