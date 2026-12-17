class Solution {

    void bfs(int start,ArrayList<ArrayList<Integer>> adj,int[] visited,int[] cnt,int[] cnt2){
        Queue<Integer> q = new LinkedList<>();
        q.offer(start);
        while(q.size()>0){
            int value = q.peek();
            cnt[0] = cnt[0] + 1;
            cnt2[0] = cnt2[0] + 1;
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

    public long countPairs(int n, int[][] edges) {
        long count = 0;
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<edges.length;i++){
            int u = edges[i][0];
            int v = edges[i][1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        int[] visited = new int[n];
        int[] cnt = {0};
        for(int i=0;i<visited.length;i++){
            if(visited[i]!=1){
                visited[i] = 1;
                int[] cnt2 = {0};
                bfs(i,adj,visited,cnt,cnt2);
                int rem = n - cnt[0];
                count = count + ((long)(cnt2[0]) * (long)(rem));
            }
        }
        return count;
    }
}