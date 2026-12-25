class NumMatrix {
    int[][] psmatrix;
    public NumMatrix(int[][] matrix) {
        int r = matrix.length;
        int c = matrix[0].length;

        psmatrix = new int[r][c];
        for(int i=0; i<r; i++){
            for(int j=0; j<c; j++){
                if(j==0) psmatrix[i][j] = matrix[i][j];
                else psmatrix[i][j] = psmatrix[i][j-1]+matrix[i][j];
            }
        }
        // System.out.println(Arrays.deepToString(psmatrix));
        for(int i=0; i<c; i++){
            for(int j=0; j<r; j++){
                if(j==0) psmatrix[j][i] = psmatrix[j][i];
                else psmatrix[j][i] = psmatrix[j-1][i]+psmatrix[j][i];
            }
        }
        // System.out.println(Arrays.deepToString(psmatrix));
    }
    
    public int sumRegion(int row1, int col1, int row2, int col2) {
        int a = (col1-1>=0)?psmatrix[row2][col1-1]:0;
        int b = (row1-1>=0)?psmatrix[row1-1][col2]:0;
        int com = (row1-1>=0 && col1-1>=0)?psmatrix[row1-1][col1-1]:0;
        return psmatrix[row2][col2] - (a+b-com);
    }
}

/**
 * Your NumMatrix object will be instantiated and called as such:
 * NumMatrix obj = new NumMatrix(matrix);
 * int param_1 = obj.sumRegion(row1,col1,row2,col2);
 */