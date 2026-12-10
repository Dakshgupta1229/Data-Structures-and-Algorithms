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
    public int[][] updateMatrix(int[][] mat) {
        int[][] visited = new int[mat.length][mat[0].length];
        Queue<Pair> q = new LinkedList<>();
        for(int i=0;i<mat.length;i++){
            for(int j=0;j<mat[i].length;j++){
                if(mat[i][j]==0){
                    q.offer(new Pair(i,j,0));
                    visited[i][j] = 1;
                }
            }
        }
        while(q.size()>0){
            int row = q.peek().first;
            int column = q.peek().second;
            int dist = q.peek().third;
            mat[row][column] = dist;
            q.poll();
            int[] delrow = {0,-1,0,1};
            int[] delcol = {-1,0,1,0};
            for(int i=0;i<delrow.length;i++){
                int new_row = row + delrow[i];
                int new_col = column + delcol[i];
                if(new_row>=0 && new_row<mat.length && new_col>=0 && new_col<mat[0].length && visited[new_row][new_col]!=1){
                    visited[new_row][new_col] = 1;
                    q.offer(new Pair(new_row,new_col,dist+1));
                }
            }
        }
        return mat;
    }
}