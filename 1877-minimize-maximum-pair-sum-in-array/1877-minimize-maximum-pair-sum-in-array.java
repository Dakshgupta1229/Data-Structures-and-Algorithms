class Solution {
    public int minPairSum(int[] nums) {
        Arrays.sort(nums);
        int i=0;
        int j=nums.length-1;
        int max_val = Integer.MIN_VALUE;
        while(i<j){
            int sum = nums[i] + nums[j];
            if(max_val<sum) max_val = sum;
            i++;
            j--;
        }
        return max_val;
    }
}