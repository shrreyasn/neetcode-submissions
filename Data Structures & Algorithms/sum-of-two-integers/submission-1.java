class Solution {
    public int getSum(int a, int b) {
        int carry = 0;
        int sum = 0;
        for(int i=0;i<32;i++){
            int x = a & 1;
            int y = b & 1;
            //NOW WE HAVE i'th bit for both
            int p = x ^ y ^ carry;
            carry = (x & y) | (x & carry) | (y & carry);
            sum = sum | (p<<i);
            a = a>>1;
            b = b>>1;
        }
        return sum;
    }
}
