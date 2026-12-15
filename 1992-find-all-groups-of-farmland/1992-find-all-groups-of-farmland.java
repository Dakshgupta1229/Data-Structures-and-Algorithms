class Pair{
    int first;
    int second;
    Pair(int first,int second){
        this.first = first;
        this.second = second;
    }
}

class Solution {

    void bfs(int row,int column,int[][] land,int[][] visited,ArrayList<Pair> list){
    Queue<Pair> q = new LinkedList<>();
    q.offer(new Pair(row,column));
    while(q.size()>0){
        int r = q.peek().first;
        int c = q.peek().second;
        q.poll();
        list.add(new Pair(r,c));
        int[] delrow = {0,-1,0,1};
        int[] delcol = {-1,0,1,0};
        for(int i=0;i<delrow.length;i++){
            int new_row = delrow[i] + r;
            int new_col = delcol[i] + c;
            if(new_row>=0 && new_row<land.length && new_col>=0 && new_col<land[0].length && visited[new_row][new_col]!=1 && land[new_row][new_col]==1){
                visited[new_row][new_col] = 1;
                q.offer(new Pair(new_row,new_col));
            }
        }
    }
}

    public int[][] findFarmland(int[][] land) {
        int[][] visited = new int[land.length][land[0].length];
        ArrayList<ArrayList<Integer>> result = new ArrayList<>();
        for(int i=0;i<land.length;i++){
            for(int j=0;j<land[i].length;j++){
                if(land[i][j]==1 && visited[i][j]!=1){
                    ArrayList<Pair> list = new ArrayList<>();
                    visited[i][j] = 1;
                    bfs(i,j,land,visited,list);
                    result.add(new ArrayList<>());
                    result.get(result.size()-1).add(list.get(0).first);
                    result.get(result.size()-1).add(list.get(0).second);
                    result.get(result.size()-1).add(list.get(list.size()-1).first);
                    result.get(result.size()-1).add(list.get(list.size()-1).second);
                }
            }
        }
        int[][] result2 = new int[result.size()][4];
        for(int i=0;i<result.size();i++){
            ArrayList<Integer> res = result.get(i);
            for(int j=0;j<res.size();j++){
                result2[i][j] = res.get(j);
            }
        }
        return result2;
    }
}