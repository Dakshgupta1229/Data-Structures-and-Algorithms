class Solution {
    public int longestOnes(int[] nums, int k) {
        int count_zero = 0;
        int max_len = 0;
        int j=0;
        int i=0;
        while(j<nums.length){
            if(nums[j]==0) count_zero++;
            if(count_zero>k){
                if(max_len<j-i) max_len = j-i;
                while(nums[i]!=0 && i<nums.length) i++;
                i++;
                count_zero--;
            }
            j++;
        }
        if(max_len<nums.length-i) max_len = nums.length - i;
        return max_len;
    }
}