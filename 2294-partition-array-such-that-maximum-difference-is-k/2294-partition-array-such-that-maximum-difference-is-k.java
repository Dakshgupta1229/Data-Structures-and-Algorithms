class Solution {
    public int partitionArray(int[] nums, int k) {
        int count = 0;
        Arrays.sort(nums);
        int idx = 0;
        for(int i=1;i<nums.length;i++){
            if(nums[i]-nums[idx]>k){
                count++;
                idx = i;
            }
        }
        return count+1;
    }
}