class Pair{
    int first;
    int second;
    int third;
    Pair(int first,int second,int third){
        this.first = first;
        this.second = second;
        this.third = third;
    }
}

class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        int[][] distance = new int[grid.length][grid[0].length];
        for(int i=0;i<distance.length;i++){
            for(int j=0;j<distance[i].length;j++){
                distance[i][j] = Integer.MAX_VALUE;
            }
        }
        if(grid[0][0]==1) return -1;
        Queue<Pair> q = new LinkedList<>();
        distance[0][0] = 1;
        q.offer(new Pair(1,0,0));
        while(q.size()>0){
            int dist = q.peek().first;
            int row = q.peek().second;
            int col = q.peek().third;
            q.poll();
            int[] delrow = {0,-1,0,1,-1,-1,1,1};
            int[] delcol = {-1,0,1,0,-1,1,-1,1};
            for(int i=0;i<delrow.length;i++){
                int new_row = delrow[i] + row;
                int new_col = delcol[i] + col;
                if(new_row>=0 && new_row<grid.length && new_col>=0 && new_col<grid[0].length && grid[new_row][new_col]==0 && distance[new_row][new_col]>dist+1){
                    distance[new_row][new_col] = dist + 1;
                    q.offer(new Pair(dist+1,new_row,new_col));
                }
            }
        }
        if(distance[grid.length-1][grid[0].length-1]==Integer.MAX_VALUE) return -1;
        return distance[grid.length-1][grid[0].length-1];
    }
}