class Solution {
    public int countDistinctIntegers(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for(int i=0;i<nums.length;i++){
            int ele = nums[i];
            set.add(ele);
            int r = 0;
            while(ele!=0){
                r = r * 10;
                r = r + ele%10;
                ele = ele/10;
            }
            set.add(r);
        }
        return set.size();
    }
}