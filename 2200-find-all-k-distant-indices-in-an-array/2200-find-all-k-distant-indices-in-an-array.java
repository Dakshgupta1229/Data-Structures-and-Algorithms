class Solution {
    public List<Integer> findKDistantIndices(int[] nums, int key, int k) {
        List<Integer> list = new ArrayList<>();
        Set<Integer> set = new HashSet<>();
        for(int i=0;i<nums.length;i++){
            if(nums[i]==key) set.add(i);
        }
        for(int i=0;i<nums.length;i++){
            for(Integer p:set){
                if(Math.abs(i-p)<=k){
                    list.add(i);
                    break;
                }
            }
        }
        return list;
    }
}