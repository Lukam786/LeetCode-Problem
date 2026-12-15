class Solution {
    public void rotate(int[][] matrix) {
      int n=matrix.length;
      int col=0;
      while(col<n){
        for(int row=col+1; row<n; row++){
            int temp=matrix[row][col];
            matrix[row][col]=matrix[col][row];
            matrix[col][row]=temp;
        }
        col++;
      }  

      for(int r=0; r<matrix.length; r++){
        int left=0;
        int right=matrix.length-1;
        while(left<right){
            int temp=matrix[r][left];
            matrix[r][left]=matrix[r][right];
            matrix[r][right]=temp;
            left++;
            right--;
        }
      }
     
    }
}