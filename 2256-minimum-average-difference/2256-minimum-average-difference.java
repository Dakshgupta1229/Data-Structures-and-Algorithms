class Solution {
    public int minimumAverageDifference(int[] nums) {
        int min_diff = Integer.MAX_VALUE;
        int idx = -1;
        long sum1 = 0;
        long sum2 = 0;
        for(int i=0;i<nums.length;i++) sum1 = sum1 + (long)nums[i];
        for(int i=0;i<nums.length;i++){
            sum2 = sum2 + (long)nums[i];
            sum1 = sum1 - (long)nums[i];
            long first = (sum2)/(long)(i+1);
            long second = (long)0;
            long div = (long)nums.length-i-1;
            if(div!=0) second = (sum1)/div;
            long result = (long)Math.abs(first - second);
            if(min_diff>(int)result){
                min_diff = (int)result;
                idx = i;
            }
        }
        return idx;
    }
}