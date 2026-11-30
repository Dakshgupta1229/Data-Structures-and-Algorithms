class Solution {
    public boolean canJump(int[] nums) {
        int max_idx = 0;
        for(int i=0;i<nums.length;i++){
            if(i>max_idx) return false;
            if(max_idx<nums[i]+i) max_idx = nums[i] + i;
        }
        return true;
    }
}