class Solution {
    public int countDigitOccurrences(int[] nums, int digit) {
        int count = 0;
        for(int i=0;i<nums.length;i++){
            int ele = nums[i];
            while(ele!=0){
                if(ele%10==digit) count++;
                ele = ele/10;
            }
        }
        return count;
    }
}