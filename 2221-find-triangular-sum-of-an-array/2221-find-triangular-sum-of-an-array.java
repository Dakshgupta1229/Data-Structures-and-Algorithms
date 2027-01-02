class Solution {
    public int triangularSum(int[] nums) {
        int n = nums.length;
        while(n>1){
            List<Integer> list = new ArrayList<>();
            for(int i=0;i<n-1;i++){
                list.add((nums[i]+nums[i+1])%10);
            }
            for(int i=0;i<list.size();i++){
                nums[i] = list.get(i);
            }
            n--;
        }
        return nums[0];
    }
}