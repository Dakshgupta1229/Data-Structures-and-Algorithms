class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        List<Integer> list = new ArrayList<>();
        Queue<Integer> q = new LinkedList<>();
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<graph.length;i++){
            adj.add(new ArrayList<>());
        }
        int[] indegree = new int[graph.length];
        for(int i=0;i<graph.length;i++){
            for(int j=0;j<graph[i].length;j++){
                int ele = graph[i][j];
                adj.get(ele).add(i);
                indegree[i]++;
            }
        }
        for(int i=0;i<indegree.length;i++){
            if(indegree[i]==0) q.offer(i);
        }
        while(q.size()>0){
            int ele = q.peek();
            q.poll();
            list.add(ele);
            ArrayList<Integer> list2 = adj.get(ele);
            for(int i=0;i<list2.size();i++){
                int ele2 = list2.get(i);
                indegree[ele2]--;
                if(indegree[ele2]==0) q.offer(ele2);
            }
        }
        Collections.sort(list);
        return list;
        
    }
}