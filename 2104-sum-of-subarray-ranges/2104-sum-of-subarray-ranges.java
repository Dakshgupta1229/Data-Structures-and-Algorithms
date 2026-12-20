class Solution {
    public long subArrayRanges(int[] nums) {
        long sum = 0;
        for(int i=0;i<nums.length;i++){
            int min_ele = Integer.MAX_VALUE;
            int max_ele = Integer.MIN_VALUE;
            for(int j=i;j<nums.length;j++){
                if(min_ele>nums[j]) min_ele = nums[j];
                if(max_ele<nums[j]) max_ele = nums[j];
                sum = sum + (long)(max_ele - min_ele);
            }
        }
        return sum;
    }
}