class Solution {
    public int minFlips(int[][] grid) {
        int min_row = 0;
        int min_col = 0;
        for(int i=0;i<grid.length;i++){
            int i1 = 0;
            int j1=grid[0].length-1;
            while(i1<j1){
                if(grid[i][i1]!=grid[i][j1]) min_row++;
                i1++;
                j1--;
            }
        }
        for(int i=0;i<grid[0].length;i++){
            int i1 = 0;
            int j1 = grid.length-1;
            while(i1<j1){
                if(grid[i1][i]!=grid[j1][i]) min_col++;
                i1++;
                j1--;
            }
        }
        return Math.min(min_row,min_col);
    }
}