class Solution {
    public int[] processQueries(int[] queries, int m) {
        List<Integer> list = new ArrayList<>();
        for(int i=1;i<=m;i++){
            list.add(i);
        }
        List<Integer> result = new ArrayList<>();
        for(int i=0;i<queries.length;i++){
            int ele = queries[i];
            int index = -1;
            for(int j=0;j<list.size();j++){
                if(list.get(j)==ele){
                    result.add(j);
                    list.remove(j);
                    list.add(0,ele);
                    break;
                }
            }
        }
        int[] res = new int[result.size()];
        for(int i=0;i<result.size();i++){
            res[i] = result.get(i);
        }
        return res;
    }
}