class Solution {
    public int differenceOfSum(int[] nums) {
        int sum1 = 0;
        int sum2 = 0;
        for(int i=0;i<nums.length;i++){
            sum1 = sum1 + nums[i];
            int ele = nums[i];
            while(ele>0){
                sum2 = sum2 + ele%10;
                ele = ele/10;
            }
        }
        return Math.abs(sum1-sum2);
    }
}