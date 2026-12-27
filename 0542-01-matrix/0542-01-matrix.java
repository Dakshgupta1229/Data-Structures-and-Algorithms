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
        int[][] result = new int[mat.length][mat[0].length];
        Queue<Pair> q = new LinkedList<>();
        for(int i=0;i<mat.length;i++){
            for(int j=0;j<mat[0].length;j++){
                if(mat[i][j]==0){
                    q.offer(new Pair(i,j,0));
                    visited[i][j] = 1;
                }
            }
        }
        while(q.size()>0){
            int r = q.peek().first;
            int c = q.peek().second;
            int d = q.peek().third;
            q.poll();
            result[r][c] = d;
            int[] delrow = {0,-1,0,1};
            int[] delcol = {-1,0,1,0};
            for(int i=0;i<delrow.length;i++){
                int new_row = r + delrow[i];
                int new_col = c + delcol[i];
                if(new_row>=0 && new_row<mat.length && new_col>=0 && new_col<mat[0].length && visited[new_row][new_col]!=1){
                    q.offer(new Pair(new_row,new_col,d+1));
                    visited[new_row][new_col] = 1;
                }
            }
        }
        return result;
    }
}