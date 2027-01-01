class Solution {
    public int diagonalSum(int[][] mat) {
        int sum = 0;
        int col1 = 0;
        int col2 = mat[0].length-1;
        for(int i=0;i<mat.length;i++){
            if(col1==col2) sum = sum + mat[i][col1];
            else{
                sum = sum + mat[i][col1];
                sum = sum + mat[i][col2];
            }
            col1++;
            col2--;
        }
        return sum;
    }
}