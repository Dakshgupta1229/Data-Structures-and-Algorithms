class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        ArrayList<Integer> result = new ArrayList<>();
        int[] inorder = new int[numCourses];
        Queue<Integer> q = new LinkedList<>();
        for(int i=0;i<numCourses;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<prerequisites.length;i++){
            int ele1 = prerequisites[i][0];
            int ele2 = prerequisites[i][1];
            adj.get(ele2).add(ele1);
            inorder[ele1]++;
        }
        for(int i=0;i<inorder.length;i++){
            if(inorder[i]==0) q.offer(i);
        }
        while(q.size()>0){
            int ele = q.peek();
            result.add(ele);
            q.poll();
            ArrayList<Integer> list = adj.get(ele);
            for(int i=0;i<list.size();i++){
                int value = list.get(i);
                inorder[value]--;
                if(inorder[value]==0) q.offer(value);
            }
        }
        if(result.size()!=numCourses) return new int[]{};
        int[] res = new int[numCourses];
        for(int i=0;i<result.size();i++){
            res[i] = result.get(i);
        }
        
        return res;
    }
}