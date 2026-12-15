class Solution {
    public void rotate(int[][] matrix) {
        int n = matrix.length;
        int matrix1[][] = new int[n][n];

        for(int row=n-1; row>=0; row--){
            for(int col=0; col<n; col++){
                matrix1[col][n-1-row] = matrix[row][col];
            }
        }

        for(int row=0; row<n; row++){
            for(int col=0; col<n; col++){
                matrix[row][col] = matrix1[row][col];
            }
        }
    }
}