class Solution {
    public int candy(int[] ratings) {

        
        int n = ratings.length;
        if(n==1) return 1;


        int[] leftCounter = new int[n];
        int[] rightCounter = new int[n];
        int count = 0;
        int current;
        //leftCounter filling
        leftCounter[0] = 1;
        current = 1;
        for(int i=1;i<n;i++){
            if(ratings[i]>ratings[i-1]){
                leftCounter[i] = current+1;
                current++;
            }
            else{
                leftCounter[i] = 1;
                current = 1;
            }
        }

        //rightCounter filling
        rightCounter[n-1] = 1;
        current = 1;
        for(int i=n-2;i>=0;i--){
            if(ratings[i]>ratings[i+1]){
                rightCounter[i] = current+1;
                current++;
            
            }
            else{
                rightCounter[i] = 1;
                current = 1;
            }
        }

        for(int i=0;i<n;i++){
            count += Math.max(leftCounter[i],rightCounter[i]);
        }
        return count;
    }
}