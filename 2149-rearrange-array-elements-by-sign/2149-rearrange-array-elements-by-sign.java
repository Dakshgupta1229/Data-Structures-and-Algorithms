class Solution {
    public int[] rearrangeArray(int[] nums) {
        int index1 = 0;
        int index2 = 1;
        int[] result = Arrays.copyOf(nums,nums.length);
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