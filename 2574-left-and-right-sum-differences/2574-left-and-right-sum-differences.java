class Solution {
    public int[] leftRightDifference(int[] nums) {
        int[] leftsum = new int[nums.length];
        int[] rightsum = new int[nums.length];
        leftsum[0] = 0;
        rightsum[nums.length-1] = 0;
        int sum1 = 0;
        int sum2 = 0;
        sum2 = sum2 + nums[nums.length-1];
        sum1 = sum1 + nums[0];
        for(int i=1;i<nums.length;i++){
            leftsum[i] = sum1;
            sum1 = sum1 + nums[i];
        }
        for(int i=nums.length-2;i>=0;i--){
            rightsum[i] = sum2;
            sum2 = sum2 + nums[i];
        }
        int[] result = new int[nums.length];
        for(int i=0;i<nums.length;i++){
            result[i] = Math.abs(leftsum[i] - rightsum[i]);
        }
        return result;
    }
}