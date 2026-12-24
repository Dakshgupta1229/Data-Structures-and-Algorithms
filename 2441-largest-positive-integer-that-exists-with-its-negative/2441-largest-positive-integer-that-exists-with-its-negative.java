class Solution {
    public int findMaxK(int[] nums) {
        Set<Integer> set = new HashSet<>();
        Arrays.sort(nums);
        for(int i=0;i<nums.length;i++){
            if(nums[i]<0) set.add(nums[i]);
            else break;
        }
        if(set.size()==0) return -1;
        for(int i=nums.length-1;i>=0;i--){
            if(set.contains(-(nums[i]))) return nums[i];
        }
        return -1;
    }
}