class Solution {
    public int[][] reverseSubmatrix(int[][] grid, int x, int y, int k) {
        for(int i=y;i<y+k;i++){
            int index1 = x;
            int index2 = x+k-1;
            while(index1<index2){
                int temp = grid[index1][i];
                grid[index1][i] = grid[index2][i];
                grid[index2][i] = temp;
                index1++;
                index2--;
            }
        }
        return grid;
    }
}