class Solution {
    public int findCenter(int[][] edges) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<edges.length+1;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<edges.length;i++){
            int u = edges[i][0];
            int v = edges[i][1];
            adj.get(u-1).add(v-1);
            adj.get(v-1).add(u-1);
        }
        for(int i=0;i<adj.size();i++){
            ArrayList<Integer> list = adj.get(i);
            if(list.size()>1) return i+1;
        }
        return -1;
    }
}