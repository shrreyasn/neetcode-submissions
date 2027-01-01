class Solution {
    public int reverse(int x) {
        // count = 0 -> 1234/10  = 123 count = 1
        // count = 1 -> 123/10 = 12 count = 2
        // count = 2 -> 12/10 = 1 count = 3
        // count = 3 -> 1/10 = 0 count = 4
        int answer = 0;
        while(x!=0){
            if(answer>Integer.MAX_VALUE /10 || answer<Integer.MIN_VALUE/10) return 0;
            answer = answer * 10 + x%10;
            x=x/10;
        }
        return answer;
    }
}
