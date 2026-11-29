class Solution {
    public int maxIncreaseKeepingSkyline(int[][] grid) {
        int[] max_row = new int[grid.length];
        int[] max_column = new int[grid.length];
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[i].length;j++){
                max_row[i] = Math.max(max_row[i],grid[i][j]);
                max_column[j] = Math.max(max_column[j],grid[i][j]);
            }
        }
        int sum = 0;
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[i].length;j++){
                int allowed = Math.min(max_row[i],max_column[j]);
                sum = sum + (allowed - grid[i][j]);
            }
        }
        return sum;
    }
}