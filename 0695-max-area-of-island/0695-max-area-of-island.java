class Pair{
    int first;
    int second;
    Pair(int first,int second){
        this.first = first;
        this.second = second;
    }
}


class Solution {

    void bfs(int row,int column,int[][] grid,int[][] visited,int[] arr){
        Queue<Pair> q = new LinkedList<>();
        q.offer(new Pair(row,column));
        while(q.size()>0){
            int r = q.peek().first;
            int c = q.peek().second;
            arr[0] = arr[0] + 1;
            q.poll();
            int[] delrow = {0,-1,0,1};
            int[] delcol = {-1,0,1,0};
            for(int i=0;i<delrow.length;i++){
                int new_row = r + delrow[i];
                int new_col = c + delcol[i];
                if(new_row>=0 && new_row<grid.length && new_col>=0 && new_col<grid[0].length && visited[new_row][new_col]!=1 && grid[new_row][new_col]==1){
                    q.offer(new Pair(new_row,new_col));
                    visited[new_row][new_col] = 1;
                }
            }
        }
    }

    public int maxAreaOfIsland(int[][] grid) {
        int[][] visited = new int[grid.length][grid[0].length];
        int max_count = 0;
        for(int i=0;i<visited.length;i++){
            for(int j=0;j<visited[i].length;j++){
                if(visited[i][j]==0 && grid[i][j]==1){
                    int[] arr = {0};
                    visited[i][j] = 1;
                    bfs(i,j,grid,visited,arr);
                    if(max_count<arr[0]) max_count = arr[0];
                }
            }
        }
        return max_count;

    }
}