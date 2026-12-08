class Solution {
    public int findChampion(int n, int[][] edges) {
        int[] indegree = new int[n];
        for(int i=0;i<edges.length;i++){
            int first = edges[i][0];
            int second = edges[i][1];
            indegree[second]++;
        }
        int result = -1;
        int count = 0;
        for(int i=0;i<indegree.length;i++){
            if(indegree[i]==0){
                result = i;
                count++;
            }
        }
        if(count==1) return result;
        return -1;
    }
}