class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        ArrayList<Integer> result = new ArrayList<>();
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
            if(indegree[i]==0){
                q.offer(i);
            }
        }
        while(q.size()>0){
            int ele = q.peek();
            q.poll();
            result.add(ele);
            ArrayList<Integer> list = adj.get(ele);
            for(int i=0;i<list.size();i++){
                indegree[list.get(i)]--;
                if(indegree[list.get(i)]==0) q.offer(list.get(i));
            }
        }
        if(result.size()==numCourses) return true;
        return false;

    }
}