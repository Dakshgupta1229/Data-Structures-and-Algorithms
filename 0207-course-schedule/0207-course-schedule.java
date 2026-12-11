class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        int[] indegree = new int[numCourses];
        for(int i=0;i<numCourses;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<prerequisites.length;i++){
            int ele1 = prerequisites[i][0];
            int ele2 = prerequisites[i][1];
            adj.get(ele2).add(ele1);
            indegree[ele1]++;
        }
        Queue<Integer> q = new LinkedList<>();
        for(int i=0;i<indegree.length;i++){
            if(indegree[i]==0) q.offer(i);
        }
        ArrayList<Integer> result = new ArrayList<>();
        while(q.size()>0){
            int ele = q.peek();
            result.add(ele);
            q.poll();
            ArrayList<Integer> list = adj.get(ele);
            for(int i=0;i<list.size();i++){
                int value = list.get(i);
                indegree[value]--;
                if(indegree[value]==0) q.offer(value);
            }
        }
        if(result.size()==numCourses) return true;
        return false;
        
    }
}