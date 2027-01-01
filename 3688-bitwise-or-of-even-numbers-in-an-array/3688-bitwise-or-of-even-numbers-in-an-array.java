class Solution {
    public int evenNumberBitwiseORs(int[] nums) {
        int or_val = 0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]%2==0) or_val = or_val | nums[i];
        }
        return or_val;
    }
}