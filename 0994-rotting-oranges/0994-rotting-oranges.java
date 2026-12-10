class Pair{
    int first;
    int second;
    Pair(int first,int second){
        this.first = first;
        this.second = second;
    }
}


class Solution {
    public int orangesRotting(int[][] grid) {
        int[][] visited = new int[grid.length][grid[0].length];
        Queue<Pair> q = new LinkedList<>();
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[i].length;j++){
                if(grid[i][j]==2){
                    visited[i][j] = 1;
                    q.offer(new Pair(i,j));
                }
            }
        }
        int count = 0;
        while(q.size()>0){
            int n = q.size();
            boolean flag = false;
            for(int i=0;i<n;i++){
                int row = q.peek().first;
                int column = q.peek().second;
                grid[row][column] = 2;
                q.poll();
                int[] delrow = {0,-1,0,1};
                int[] delcol = {-1,0,1,0};
                for(int j=0;j<delrow.length;j++){
                    int new_row = row + delrow[j];
                    int new_col = column + delcol[j];
                    if(new_row>=0 && new_row<grid.length && new_col>=0 && new_col<grid[0].length && visited[new_row][new_col]!=1 && grid[new_row][new_col]==1){
                        flag = true;
                        visited[new_row][new_col] = 1;
                        q.offer(new Pair(new_row,new_col));
                    }
                }
            }
            if(flag==true) count++;
        }
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[i].length;j++){
                if(grid[i][j]==1) return -1;
            }
        }
        return count;
    }
}