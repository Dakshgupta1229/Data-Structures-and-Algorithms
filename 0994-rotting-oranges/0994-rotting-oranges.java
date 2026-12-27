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
        int count = 0;
        int[][] visited = new int[grid.length][grid[0].length];
        Queue<Pair> q = new LinkedList<>();
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[i].length;j++){
                if(grid[i][j]==2){
                    q.offer(new Pair(i,j));
                    visited[i][j] = 1;
                }
            }
        }
        while(q.size()>0){
            int n = q.size();
            boolean flag = false;
            while(n>0){
                int r = q.peek().first;
                int c = q.peek().second;
                grid[r][c] = 2;
                q.poll();
                int[] delrow = {0,-1,0,1};
                int[] delcol = {-1,0,1,0};
                for(int i=0;i<delrow.length;i++){
                    int new_row = r + delrow[i];
                    int new_col = c + delcol[i];
                    if(new_row>=0 && new_row<grid.length && new_col>=0 && new_col<grid[0].length && grid[new_row][new_col]==1 && visited[new_row][new_col]!=1){
                        q.offer(new Pair(new_row,new_col));
                        visited[new_row][new_col] = 1;
                        flag = true;
                    }
                }
                n--;
            }
            if(flag==true ) count++;
        }
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[i].length;j++){
                if(grid[i][j]==1) return -1;
            }
        }
        return count;
    }
}