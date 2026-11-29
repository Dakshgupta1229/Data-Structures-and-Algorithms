class Solution {
    public int findLHS(int[] nums) {
        Map<Integer,Integer> map = new TreeMap<>();
        for(int i=0;i<nums.length;i++){
            if(!map.containsKey(nums[i])) map.put(nums[i],1);
            else map.put(nums[i],map.get(nums[i])+1);
        }
        int ele1 = Integer.MIN_VALUE;
        int max_length = 0;
        for(Integer p:map.keySet()){
            if(ele1==Integer.MIN_VALUE) ele1 = p;
            else{
                if(p-ele1==1){
                    int len = map.get(p) + map.get(ele1);
                    if(max_length<len) max_length = len;
                }
                ele1 = p;
            }
        }
        return max_length;
    }
}