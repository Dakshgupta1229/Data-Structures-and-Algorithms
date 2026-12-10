class Pair{
    int first;
    int second;
    Pair(int first,int second){
        this.first = first;
        this.second = second;
    }
}

class Solution {
    public void solve(char[][] board) {
        int[][] visited = new int[board.length][board[0].length];
        Queue<Pair> q = new LinkedList<>();
        for(int i=0;i<board.length;i++){
            if(board[i][0]=='O'){
                q.offer(new Pair(i,0));
                visited[i][0] = 1;
            }
        }
        for(int i=0;i<board.length;i++){
            if(board[i][board[0].length-1]=='O'){
                q.offer(new Pair(i,board[0].length-1));
                visited[i][board[0].length-1] = 1;
            }
        }
        for(int i=0;i<board[0].length;i++){
            if(board[0][i]=='O'){
                q.offer(new Pair(0,i));
                visited[0][i] = 1;
            }
        }
        for(int i=0;i<board[0].length;i++){
            if(board[board.length-1][i]=='O'){
                q.offer(new Pair(board.length-1,i));
                visited[board.length-1][i] = 1;
            }
        }
        while(q.size()>0){
            int row = q.peek().first;
            int column = q.peek().second;
            q.poll();
            int[] delrow = {0,-1,0,1};
            int[] delcol = {-1,0,1,0};
            for(int i=0;i<delrow.length;i++){
                int new_row = row + delrow[i];
                int new_col = column + delcol[i];
                if(new_row>=0 && new_row<board.length && new_col>=0 && new_col<board[0].length && board[new_row][new_col]=='O' && visited[new_row][new_col]!=1){
                    visited[new_row][new_col] = 1;
                    q.offer(new Pair(new_row,new_col));
                }
            }
        }
        for(int i=0;i<visited.length;i++){
            for(int j=0;j<visited[i].length;j++){
                if(visited[i][j]==0){
                    board[i][j] = 'X';
                }
            }
        }
    }
}