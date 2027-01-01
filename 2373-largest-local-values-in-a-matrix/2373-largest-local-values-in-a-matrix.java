class Solution {
    public int[][] largestLocal(int[][] grid) {
        int[][] result = new int[grid.length-2][grid[0].length-2];
        for(int i=0;i<result.length;i++){
            for(int j=0;j<result[i].length;j++){
                int max_val = 0;
                for(int k=i;k<i+3;k++){
                    for(int l=j;l<j+3;l++){
                        if(max_val<grid[k][l]) max_val = grid[k][l];
                    }
                }
                result[i][j] = max_val;
            }
        }
        return result;
    }
}