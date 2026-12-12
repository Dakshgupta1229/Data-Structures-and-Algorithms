class Solution {
    public long maxProduct(int[] nums) {
        long max_ele1 = (long)Math.abs(nums[0]);
        long max_ele2 = Long.MIN_VALUE;
        int idx1 = 0;
        int idx2 = -1;
        for(int i=1;i<nums.length;i++){
            if(max_ele1<(long)Math.abs(nums[i])){
                max_ele2 = (long)max_ele1;
                max_ele1 = (long)Math.abs(nums[i]);
                idx1 = i;
            }
            if(max_ele2<(long)Math.abs(nums[i]) && i!=idx1){
                max_ele2 = (long)Math.abs(nums[i]);
                idx2 = i;
            }
        }
        long third = (long)100000;
        return (long)max_ele1 * (long)max_ele2 * (long)third;
    }
}