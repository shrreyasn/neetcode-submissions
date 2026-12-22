class Solution {
    public int removeElement(int[] nums, int val) {
        int count = 0;
        int j=0;
        int[] copy = new int[nums.length];
        for(int i=0;i<nums.length;i++){
            if(nums[i]!=val) {
                count++;
                copy[j++] = nums[i];
            }
        }
        for(int i=0;i<count;i++){
            nums[i] = copy[i];
        }

        return count;
    }    
}