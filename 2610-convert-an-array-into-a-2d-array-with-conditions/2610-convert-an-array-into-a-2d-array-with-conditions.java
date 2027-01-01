class Solution {
    public List<List<Integer>> findMatrix(int[] nums) {
        Map<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            if(!map.containsKey(nums[i])) map.put(nums[i],1);
            else map.put(nums[i],map.get(nums[i]) + 1);
        }
        int max_freq = 0;
        for(Integer p:map.keySet()){
            if(max_freq<map.get(p)) max_freq = map.get(p);
        }
        List<List<Integer>> list = new ArrayList<>();
        for(int i=0;i<max_freq;i++){
            list.add(new ArrayList<>());
        }
        for(Integer p:map.keySet()){
            for(int i=0;i<map.get(p);i++){
                list.get(i).add(p);
            }
        }
        return list;
    }
}