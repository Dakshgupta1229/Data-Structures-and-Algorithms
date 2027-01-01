class Solution {
    public int countPartitions(int[] nums) {
        int count = 0;
        int sum = 0;
        for(int i=0;i<nums.length;i++){
            sum = sum + nums[i];
        }
        int left_sum = 0;
        for(int i=0;i<nums.length-1;i++){
            left_sum = left_sum + nums[i];
            sum = sum - nums[i];
            if((left_sum-sum)%2==0) count++;
        }
        return count;
    }
}