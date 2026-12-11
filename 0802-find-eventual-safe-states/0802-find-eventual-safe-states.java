class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        List<Integer> list = new ArrayList<>();
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<graph.length;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<graph.length;i++){
            for(int j=0;j<graph[i].length;j++){
                int ele = graph[i][j];
                adj.get(ele).add(i);
            }
        }
        int[] indegree = new int[graph.length];
        for(int i=0;i<adj.size();i++){
            ArrayList<Integer> list2 = adj.get(i);
            for(int j=0;j<list2.size();j++){
                int value = list2.get(j);
                indegree[value]++;
            }
        }
        Queue<Integer> q = new LinkedList<>();
        for(int i=0;i<indegree.length;i++){
            if(indegree[i]==0) q.offer(i);
        }
        while(q.size()>0){
            int ele = q.peek();
            list.add(ele);
            q.poll();
            ArrayList<Integer> list2 = adj.get(ele);
            for(int i=0;i<list2.size();i++){
                int value = list2.get(i);
                indegree[value]--;
                if(indegree[value]==0) q.offer(value);
            }
        }
        Collections.sort(list);
        return list;
    }
}