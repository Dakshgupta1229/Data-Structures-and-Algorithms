class Solution {
    public int minElement(int[] nums) {
        int min_ele = Integer.MAX_VALUE;
        for(int i=0;i<nums.length;i++){
            int ele = nums[i];
            int sum = 0;
            while(ele!=0){
                sum = sum + ele%10;
                ele = ele/10;
            }
            if(min_ele>sum) min_ele = sum;
        }
        return min_ele;
    }
}