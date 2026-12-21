class Solution {
    public double extremumRatioSum(int[] nums) {
        double result = 0;
        for(int i=0;i<nums.length;i++){
            int min_value = Integer.MAX_VALUE;
            int max_value = Integer.MIN_VALUE;
            for(int j=i;j<nums.length;j++){
                if(min_value>nums[j]) min_value = nums[j];
                if(max_value<nums[j]) max_value = nums[j];
                result = result + ((double)max_value/(double)min_value);
            }
        }
        return result;
    }
}