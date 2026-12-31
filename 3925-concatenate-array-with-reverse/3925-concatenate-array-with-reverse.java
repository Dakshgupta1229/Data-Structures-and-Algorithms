class Solution {
    public int[] concatWithReverse(int[] nums) {
        int[] result = new int[nums.length*2];
        for(int i=0;i<nums.length;i++){
            result[i] = nums[i];
        }
        int index = nums.length;
        for(int i=nums.length-1;i>=0;i--){
            result[index] = nums[i];
            index++;
        }
        return result;
    }
}