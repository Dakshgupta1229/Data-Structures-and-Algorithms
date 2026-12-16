class Pair{
    int first;
    int second;
    Pair(int first,int second){
        this.first = first;
        this.second = second;
    }
}

class Solution {

    void bfs(int row,int column,int[][] grid,int[][] visited,long[] sum){
        Queue<Pair> q = new LinkedList<>();
        q.offer(new Pair(row,column));
        while(q.size()>0){
            int r = q.peek().first;
            int c = q.peek().second;
            sum[0] = (long)sum[0] + (long)grid[r][c];
            q.poll();
            int[] delrow = {0,-1,0,1};
            int[] delcol = {-1,0,1,0};
            for(int i=0;i<delrow.length;i++){
                int newrow = r + delrow[i];
                int newcol = c + delcol[i];
                if(newrow>=0 && newrow<visited.length && newcol>=0 && newcol<visited[0].length && grid[newrow][newcol]!=0 && visited[newrow][newcol]!=1){
                    visited[newrow][newcol] = 1;
                    q.offer(new Pair(newrow,newcol));
                }
            }
        }
    }

    public int countIslands(int[][] grid, int k) {
        int[][] visited = new int[grid.length][grid[0].length];
        int count = 0;
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[i].length;j++){
                if(grid[i][j]!=0 && visited[i][j]!=1){
                    visited[i][j] = 1;
                    long[] sum = {0};
                    bfs(i,j,grid,visited,sum);
                    if(sum[0]%(long)k==0) count++;
                }
            }
        }
        return count;
    }
}