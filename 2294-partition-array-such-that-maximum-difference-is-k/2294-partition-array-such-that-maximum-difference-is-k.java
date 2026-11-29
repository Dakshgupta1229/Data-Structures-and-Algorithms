class Solution {
    public int partitionArray(int[] nums, int k) {
        if(nums.length==1) return 1;
        Arrays.sort(nums);
        int min_ele = nums[0];
        int count = 0;
        for(int i=1;i<nums.length;i++){
            if(nums[i]-min_ele<=k) continue;
            else{
                count++;
                min_ele = nums[i];
            }
        }
        if(nums[nums.length-1]-min_ele<=k) count++;
        return count;
    }
}