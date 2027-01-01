class Solution {
    public int[] countBits(int n) {
        if(n==0) return new int[1];
        int[] res = new int[n+1];
        int i = n;
        while(n>0){
            int copy = n;
            int count = 0;
            while(copy!=0){
                copy = copy & (copy-1);
                count++;
            }
            res[i] = count;
            i--;
            n--;
        }
        res[0] = 0;
        return res;
    }
}
