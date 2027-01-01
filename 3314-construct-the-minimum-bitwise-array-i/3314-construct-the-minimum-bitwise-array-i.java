class Solution {
    public int[] minBitwiseArray(List<Integer> nums) {
        int[] result = new int[nums.size()];
        Arrays.fill(result,-1);
        for(int i=0;i<nums.size();i++){
            int ele = nums.get(i);
            for(int j=1;j<=ele;j++){
                int value = (j | (j+1));
                if(value==nums.get(i)){
                    result[i] = j;
                    break;
                }
            }
        }
        return result;
    }
}