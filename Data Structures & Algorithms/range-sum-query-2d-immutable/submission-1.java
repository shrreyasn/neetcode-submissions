class NumMatrix {
    int[][] sumgrid;
    public NumMatrix(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;

        sumgrid = new int[rows][cols];

        sumgrid[0][0] = matrix[0][0];
        // top row and first col initialization
        int sum = 0;
        for (int i = 0; i < rows; i++) {
            sum = sum + matrix[i][0];
            sumgrid[i][0] = sum;
        }

        sum = 0;
        for (int i = 0; i < cols; i++) {
            sum = sum + matrix[0][i];
            sumgrid[0][i] = sum;
        }

        // rest of the matrix initialization

        for (int i = 1; i < rows; i++) {
            for (int j = 1; j < cols; j++) {
                sumgrid[i][j] = sumgrid[i - 1][j] + sumgrid[i][j - 1] - sumgrid[i - 1][j - 1] + matrix[i][j];
            }
        }
    }

    public int sumRegion(int row1, int col1, int row2, int col2) {
        if(row1==0 && col1 ==0){
            return sumgrid[row2][col2];
        }
        if(row1==0){
            return sumgrid[row2][col2] - sumgrid[row2][col1-1];
        }

        if(col1==0){
            return sumgrid[row2][col2] - sumgrid[row1-1][col2];
        }
        
        return sumgrid[row2][col2] - sumgrid[row1 - 1][col2] - sumgrid[row2][col1 - 1] + sumgrid[row1-1][col1-1];
    }
}

/**
 * Your NumMatrix object will be instantiated and called as such:
 * NumMatrix obj = new NumMatrix(matrix);
 * int param_1 = obj.sumRegion(row1,col1,row2,col2);
 */