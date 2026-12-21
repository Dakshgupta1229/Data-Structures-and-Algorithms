class Solution {
    public int minimumSubarrayLength(int[] nums, int k) {
        int min_length = Integer.MAX_VALUE;
        for(int i=0;i<nums.length;i++){
            int value = 0;
            for(int j=i;j<nums.length;j++){
                value = value | nums[j];
                if(value>=k){
                    if(min_length>(j-i+1)) min_length = j-i+1;
                }
            }
        }
        if(min_length==Integer.MAX_VALUE) return -1;
        return min_length;
    }
}