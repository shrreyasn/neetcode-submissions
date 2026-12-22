class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        //create the array that stores the values of how many passengers per location
        //but first i need to find the farthest we go to
        int farthest = Integer.MIN_VALUE;
        for(int i=0;i<trips.length;i++){
            farthest = Math.max(farthest,trips[i][2]);
        }
        int[] number = new int[farthest+1];

        //number is by default initialized to all 0's.
        for(int i=0;i<trips.length;i++){
            for(int j=trips[i][1];j<trips[i][2];j++){
                number[j] += trips[i][0];
            }
        }

        //now the number array has been initialized, check for any exceeding capacity
        for(int i=0;i<number.length;i++){
            if(number[i]>capacity) return false;
        }
        return true;
        
    }
}