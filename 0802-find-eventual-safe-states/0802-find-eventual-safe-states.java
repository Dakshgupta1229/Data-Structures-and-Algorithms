class Solution {

    boolean dfs(int start,ArrayList<ArrayList<Integer>> adj,int[] visited,int[] pathvisited,int[] check){
        visited[start] = 1;
        pathvisited[start] = 1;
        ArrayList<Integer> list = adj.get(start);
        for(int i=0;i<list.size();i++){
            int ele = list.get(i);
            if(visited[ele]!=1){
                if(dfs(ele,adj,visited,pathvisited,check)) return true;
            }
            else if(visited[ele]==1 && pathvisited[ele]==1) return true;
        }
        pathvisited[start] = 0;
        check[start] = 1;
        return false;
    }

    public List<Integer> eventualSafeNodes(int[][] graph) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<graph.length;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<graph.length;i++){
            for(int j=0;j<graph[i].length;j++){
                int ele = graph[i][j];
                adj.get(i).add(ele);
            }
        }
        int[] visited = new int[graph.length];
        int[] pathvisited = new int[graph.length];
        int[] check = new int[graph.length];
        for(int i=0;i<visited.length;i++){
            if(visited[i]!=1){
                dfs(i,adj,visited,pathvisited,check);
            }
        }
        List<Integer> result = new ArrayList<>();
        for(int i=0;i<check.length;i++){
            if(check[i]==1) result.add(i);
        }
        return result;
    }
}