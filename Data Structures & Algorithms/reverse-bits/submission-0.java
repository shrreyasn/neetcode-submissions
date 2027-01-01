class Solution {
    public int reverseBits(int n) {
        long answer = 0;
        int current_power = 31;

        for(int i=0;i<32;i++){
            //get the last digit
            int x = n & 1;
            if(x==1) answer += Math.pow(2,current_power);
            current_power--;
            n=n>>1;
        }
        return (int)answer;
    }
}
