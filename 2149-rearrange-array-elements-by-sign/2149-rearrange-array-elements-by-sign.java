class Solution {
    public int[] rearrangeArray(int[] nums) {
        int[] result = new int[nums.length];
        int index1 = 0;
        int index2 = 1;
        for(int i=0;i<nums.length;i++){
            if(nums[i]>=0){
                result[index1] = nums[i];
                index1+=2;
            }
            else{
                result[index2] = nums[i];
                index2+=2;
            }
        }
        return result;
    }
}