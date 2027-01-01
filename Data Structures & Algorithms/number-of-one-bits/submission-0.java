class Solution {
    public int hammingWeight(int n) {
        int count = 0;
        for(int i=0;i<32;i++){
            //check the last digit
            int digit = n & 1;
            if(digit==1) count++;
            //shift by one to the right
            n=n>>1;
        }
        return count;
    }
}
