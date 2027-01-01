class Solution {
    public double minimumAverage(int[] nums) {
        double min_val = Double.MAX_VALUE;
        Arrays.sort(nums);
        int i=0;
        int j=nums.length-1;
        while(i<j){
            double sum = (double)nums[i] + (double)nums[j];
            if(min_val>(double)(sum/2.0)){
                min_val = (double)sum/2.0;
            }
            i++;
            j--;
        }
        return min_val;
    }
}