class Solution {

    void bfs(int start,ArrayList<ArrayList<Integer>> adj,int[] visited){
        Queue<Integer> q = new LinkedList<>();
        q.offer(start);
        while(q.size()>0){
            int ele = q.peek();
            q.poll();
            ArrayList<Integer> list = adj.get(ele);
            for(int i=0;i<list.size();i++){
                int value = list.get(i);
                if(visited[value]!=1){
                    visited[value] = 1;
                    q.offer(value);
                }
            }
        }
    }

    public int findCircleNum(int[][] isConnected) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<isConnected.length;i++) adj.add(new ArrayList<>());
        for(int i=0;i<isConnected.length;i++){
            for(int j=0;j<isConnected[i].length;j++){
                if(isConnected[i][j]==1){
                    if(i!=j){
                        adj.get(i).add(j);
                    }
                }
            }
        }
        int count = 0;
        int[] visited = new int[adj.size()];
        for(int i=0;i<visited.length;i++){
            if(visited[i]!=1){
                count++;
                visited[i] = 1;
                bfs(i,adj,visited);
            }
        }
        return count;
    }
}