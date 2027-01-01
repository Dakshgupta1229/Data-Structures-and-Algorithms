class Solution {
    public int[] numberGame(int[] nums) {
        int[] result = new int[nums.length];
        Arrays.sort(nums);
        int i=0;
        int j=1;
        int index = 0;
        while(j<nums.length){
            result[index] = nums[j];
            index++;
            result[index] = nums[i];
            index++;
            i+=2;
            j+=2;
        }
        return result;
    }
}