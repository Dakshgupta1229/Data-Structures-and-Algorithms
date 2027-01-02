class Solution {
    public int minOperations(int[] nums) {
        int count = 0;
        for(int i=1;i<nums.length;i++){
            int diff = nums[i] - nums[i-1];
            if(diff<=0){
                nums[i] = nums[i] + Math.abs(diff) + 1;
                count = count + Math.abs(diff) + 1;
            }
        }
        return count;
    }
}