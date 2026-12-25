class Solution {
    public int removeDuplicates(int[] nums) {
        Set<Integer> set = new TreeSet<>();
        for(int i=0;i<nums.length;i++){
            set.add(nums[i]);
        }
        int index = 0;
        for(Integer p:set){
            nums[index] = p;
            index++;
        }
        return set.size();
    }
}