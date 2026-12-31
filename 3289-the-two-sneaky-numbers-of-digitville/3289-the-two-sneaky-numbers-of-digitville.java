class Solution {
    public int[] getSneakyNumbers(int[] nums) {
        Map<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            if(!map.containsKey(nums[i])) map.put(nums[i],1);
            else map.put(nums[i],map.get(nums[i]) + 1);
        }
        List<Integer> list = new ArrayList<>();
        for(Integer p:map.keySet()){
            if(map.get(p)==2) list.add(p);
        }
        int[] result = new int[2];
        for(int i=0;i<list.size();i++){
            result[i] = list.get(i);
        }
        return result;
    }
}