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
        distance[0][0] = 1;
        Queue<Pair> q = new LinkedList<>();
        q.offer(new Pair(1,0,0));
        while(q.size()>0){
            int dist = q.peek().first;
            int row = q.peek().second;
            int col = q.peek().third;
            q.poll();
            int[] delrow = {-1,0,1,0,-1,-1,1,1};
            int[] delcol = {0,-1,0,1,-1,1,-1,1};
            for(int i=0;i<delrow.length;i++){
                int newrow = delrow[i] + row;
                int newcol = delcol[i] + col;
                if(newrow>=0 && newrow<grid.length && newcol>=0 && newcol<grid[0].length && grid[newrow][newcol]==0 && distance[newrow][newcol]>dist+1){
                    distance[newrow][newcol] = dist + 1;
                    q.offer(new Pair(dist+1,newrow,newcol));
                }
            }
        }
        if(distance[grid.length-1][grid[0].length-1]==Integer.MAX_VALUE){
            return -1;
        }
        return distance[grid.length-1][grid[0].length-1];
    }
}