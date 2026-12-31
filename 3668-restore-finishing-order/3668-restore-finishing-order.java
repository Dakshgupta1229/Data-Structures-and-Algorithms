class Solution {
    public int[] recoverOrder(int[] order, int[] friends) {
        Set<Integer> set = new HashSet<>();
        for(int i=0;i<friends.length;i++){
            set.add(friends[i]);
        }
        int[] result = new int[friends.length];
        int index = 0;
        for(int i=0;i<order.length;i++){
            int ele = order[i];
            if(set.contains(ele)){
                result[index] = ele;
                index++;
            }
        }
        return result;
    }
}