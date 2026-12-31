class Solution {
    public int[] shuffle(int[] nums, int n) {
        int[] result = new int[2*n];
        int index1 = 0;
        int index2 = n;
        for(int i=0;i<nums.length;i+=2){
            result[i] = nums[index1];
            result[i+1] = nums[index2];
            index1++;
            index2++;
        }
        return result;
    }
}