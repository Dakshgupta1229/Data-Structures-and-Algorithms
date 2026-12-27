class Pair{
    int first;
    int second;
    Pair(int first,int second){
        this.first = first;
        this.second = second;
    }
}

class Solution {
    public int numEnclaves(int[][] grid) {
        int count = 0;
        Queue<Pair> q = new LinkedList<>();
        int[][] visited = new int[grid.length][grid[0].length];
        for(int i=0;i<grid.length;i++){
            if(grid[i][0]==1){
                q.offer(new Pair(i,0));
                visited[i][0] = 1;
            }
        }
        for(int i=0;i<grid.length;i++){
            if(grid[i][grid[0].length-1]==1){
                q.offer(new Pair(i,grid[i].length-1));
                visited[i][grid[0].length-1] = 1;
            }
        }
        for(int i=0;i<grid[0].length;i++){
            if(grid[0][i]==1){
                q.offer(new Pair(0,i));
                visited[0][i] = 1;
            }
        }
        for(int i=0;i<grid[0].length;i++){
            if(grid[grid.length-1][i]==1){
                q.offer(new Pair(grid.length-1,i));
                visited[grid.length-1][i] = 1;
            }
        }
        while(q.size()>0){
            int row = q.peek().first;
            int col = q.peek().second;
            q.poll();
            int[] delrow = {0,-1,0,1};
            int[] delcol = {-1,0,1,0};
            for(int i=0;i<delrow.length;i++){
                int new_row = row + delrow[i];
                int new_col = col + delcol[i];
                if(new_row>=0 && new_row<grid.length && new_col>=0 && new_col<grid[0].length && grid[new_row][new_col]==1 && visited[new_row][new_col]!=1){
                    q.offer(new Pair(new_row,new_col));
                    visited[new_row][new_col] = 1;
                }
            }
        }
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[i].length;j++){
                if(grid[i][j]==1 && visited[i][j]!=1){
                    count++;
                }
            }
        }
        return count;
    }
}