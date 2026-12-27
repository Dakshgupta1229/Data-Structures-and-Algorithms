class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        ArrayList<Integer> list = new ArrayList<>();
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<numCourses;i++){
            adj.add(new ArrayList<>());
        }
        int[] indegree = new int[numCourses];
        for(int i=0;i<prerequisites.length;i++){
            int ele1 = prerequisites[i][0];
            int ele2 = prerequisites[i][1];
            indegree[ele1]++;
            adj.get(ele2).add(ele1);
        }
        Queue<Integer> q = new LinkedList<>();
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
        if(list.size()!=numCourses) return new int[]{};
        int[] result = new int[list.size()];
        for(int i=0;i<list.size();i++){
            result[i] = list.get(i);
        }
        return result;
    }
}