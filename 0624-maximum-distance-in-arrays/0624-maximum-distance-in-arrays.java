class Solution {
    public int maxDistance(List<List<Integer>> arrays) {
        int min_ele = Integer.MAX_VALUE;
        int max_ele = Integer.MIN_VALUE;
        int result = Integer.MIN_VALUE;
        for(int i=0;i<arrays.size();i++){
            List<Integer> list = arrays.get(i);
            if(i==0){
                min_ele = list.get(0);
                max_ele = list.get(list.size()-1);
            }
            else{
                int ele1 = list.get(0);
                int ele2 = list.get(list.size()-1);
                if(result<Math.abs(min_ele - ele2)) result = Math.abs(min_ele - ele2);
                if(result<Math.abs(max_ele - ele1)) result = Math.abs(max_ele - ele1);
            }
            min_ele = Math.min(min_ele,list.get(0));
            max_ele = Math.max(max_ele,list.get(list.size()-1));
        }
        return result;
    }
}