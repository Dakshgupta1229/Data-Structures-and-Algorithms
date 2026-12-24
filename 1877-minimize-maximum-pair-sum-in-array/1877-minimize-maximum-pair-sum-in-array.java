class Solution {
    public int minPairSum(int[] nums) {
        Arrays.sort(nums);
        int max_sum = 0;
        for(int i=0;i<=nums.length/2;i++){
            int sum = nums[i] + nums[nums.length-i-1];
            if(max_sum<sum) max_sum = sum;
        }
        return max_sum;
    }
}