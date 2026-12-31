class Solution {
    public int[] plusOne(int[] digits) {
        int n = digits.length;
        if(digits[n-1]!=9){
            digits[n-1]++;
            return digits;
        }

        //otherwise we have a 9 as last digit.
        int i = n-1;
        int carry = 0;
        while(i>=0 && digits[i]==9 ){
            digits[i] = 0;
            i--;
            carry = 1;
        }
        if(carry == 1){
            if(i==-1){
                //we came to the end and there's still a carry so 
                int[] result = new int[n+1];
                result[0] = 1;
                for(int j=1;j<n+1;j++){
                    result[j] = digits[j-1];
                }
                return result;
                
            }
            else{
                // 8 9 9 now is 8 0 0 with carry = 1
                digits[i]++;
                return digits;
            }
        }
        return digits;

    }
}
