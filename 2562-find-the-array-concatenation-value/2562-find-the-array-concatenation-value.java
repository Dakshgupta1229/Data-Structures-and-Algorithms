class Solution {
    public long findTheArrayConcVal(int[] nums) {
        int i=0;
        int j=nums.length-1;
        long sum = 0;
        while(i<j){
            String str = "";
            str = str + Integer.toString(nums[i]);
            str = str + Integer.toString(nums[j]);
            long value = (long)(Integer.parseInt(str));
            sum = sum + value;
            i++;
            j--;
        }
        if(i==j) sum = sum + (long)nums[i];
        return sum;
    }
}