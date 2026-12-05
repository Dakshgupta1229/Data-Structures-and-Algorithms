class Solution {

    void bfs(int start,ArrayList<ArrayList<Integer>> adj,int[] visited){
        Queue<Integer> q = new LinkedList<>();
        q.offer(start);
        visited[start] = 1;
        while(q.size()>0){
            int value = q.peek();
            q.poll();
            ArrayList<Integer> list = adj.get(value);
            for(int i=0;i<list.size();i++){
                int ele = list.get(i);
                if(visited[ele]!=1){
                    visited[ele] = 1;
                    q.offer(ele);
                }
            }
        }
    }

    public int findCircleNum(int[][] isConnected) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<isConnected.length;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<isConnected.length;i++){
            for(int j=0;j<isConnected[i].length;j++){
                if(isConnected[i][j]==1){
                    if(i!=j){
                        adj.get(i).add(j);
                    }
                }
            }
        }
        int[] visited = new int[isConnected.length];
        int count = 0;
        for(int i=0;i<visited.length;i++){
            if(visited[i]!=1){
                count++;
                bfs(i,adj,visited);
            }
        }
        return count;
    }
}