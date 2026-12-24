class Solution {
    public double minimumAverage(int[] nums) {
        Arrays.sort(nums);
        ArrayList<Double> list = new ArrayList<>();
        for(int i=0;i<nums.length/2;i++){
            double sum = (double)((double)nums[i] + (double)nums[nums.length-i-1])/2.0;
            list.add(sum);
        }
        double min_val = Double.MAX_VALUE;
        for(int i=0;i<list.size();i++){
            if(min_val>list.get(i)) min_val = list.get(i);
        }
        return min_val;
    }
}