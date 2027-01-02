class Solution {
    public int[] getMaximumXor(int[] nums, int maximumBit) {
        int[] result = new int[nums.length];
        int xor_value = 0;
        int max_limit = (int)(Math.pow(2,maximumBit) - 1);
        for(int i=0;i<nums.length;i++) xor_value = xor_value ^ nums[i];
        for(int i=0;i<nums.length;i++){
            result[i] = xor_value ^ max_limit;
            xor_value = xor_value ^ nums[nums.length-i-1];
        }
        return result;
    }
}