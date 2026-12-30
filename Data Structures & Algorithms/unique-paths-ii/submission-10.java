class Solution {
    int m;
    int n;
    private int recursiveCounter(int[][] obstacleGrid,int[][] memo, int r , int c){
        
        if(r>m || c>n){
            return 0;
        }

        if(memo[r][c]!=-1) return memo[r][c];
        
        if(r==m && c==n && obstacleGrid[m][n]==0) return 1;
        
        
        if(obstacleGrid[r][c]==1){
            memo[r][c] = 0;
            return 0;
        }
        int right = recursiveCounter(obstacleGrid,memo,r,c+1);
        int down = recursiveCounter(obstacleGrid,memo,r+1,c);

        memo[r][c] = right + down;
        return memo[r][c];

    }
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        
        this.m = obstacleGrid.length-1;
        this.n = obstacleGrid[0].length -1;

        if(obstacleGrid[0][0]==1) return 0;
        if(obstacleGrid[m][n]==1) return 0;
        
        int[][] memo = new int[m+1][n+1];
        for(int[] row : memo) Arrays.fill(row,-1);

        return recursiveCounter(obstacleGrid,memo,0,0);
    }
}