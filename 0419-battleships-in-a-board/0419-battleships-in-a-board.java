class Pair{
    int first;
    int second;
    Pair(int first,int second){
        this.first = first;
        this.second = second;
    }
}
class Solution {

    void bfs(int row,int column,char[][] board,int[][] visited){
        Queue<Pair> q = new LinkedList<>();
        q.offer(new Pair(row,column));
        while(q.size()>0){
            int r = q.peek().first;
            int c = q.peek().second;
            q.poll();
            int[] delrow = {0,-1,0,1};
            int[] delcol = {-1,0,1,0};
            for(int i=0;i<delrow.length;i++){
                int new_row = r + delrow[i];
                int new_col = c + delcol[i];
                if(new_row>=0 && new_row<board.length && new_col>=0 && new_col<board[0].length && visited[new_row][new_col]!=1 && board[new_row][new_col]=='X'){
                    visited[new_row][new_col] = 1;
                    q.offer(new Pair(new_row,new_col));
                }
            }
        }
    }

    public int countBattleships(char[][] board) {
        int[][] visited = new int[board.length][board[0].length];
        int count = 0;
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board[i].length;j++){
                if(board[i][j]=='X' && visited[i][j]!=1){
                    visited[i][j] = 1;
                    count++;
                    bfs(i,j,board,visited);
                }
            }
        }
        return count;
    }
}