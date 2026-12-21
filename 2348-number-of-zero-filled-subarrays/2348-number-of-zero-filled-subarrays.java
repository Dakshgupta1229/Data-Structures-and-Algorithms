class Solution {
    public long zeroFilledSubarray(int[] nums) {
        long count = 0;
        int ele = Integer.MIN_VALUE;
        long result = 0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==0){
                ele = 0;
                count++;
            }
            else if(ele==nums[i]){
                count++;
            }
            else{
                result = result + (((long)count * ((long)count+1))/(long)2);
                count = 0;
                ele = Integer.MIN_VALUE;
            }
        }
        if(count!=0) result = result + (((long)count * ((long)count+1))/(long)2);
        return result;
    }
}