class Solution {
    public List<List<Integer>> groupThePeople(int[] groupSizes) {
        List<List<Integer>> list = new ArrayList<>();
        while(true){
            boolean flag = false;
            int size = -1;
            List<Integer> list2 = new ArrayList<>();
            for(int i=0;i<groupSizes.length;i++){
                if(groupSizes[i]!=-1){
                    size = groupSizes[i];
                    break;
                }
            }
            for(int i=0;i<groupSizes.length;i++){
                if(groupSizes[i]==size){
                    list2.add(i);
                    groupSizes[i] = -1;
                    if(list2.size()==size) break;
                }
            }
            if(size==-1) break;
            list.add(new ArrayList<>(list2));
        }
        return list;
    }
}