class Solution {
    public int sumIndicesWithKSetBits(List<Integer> nums, int k) {
        int sum = 0;
        for(int i=0;i<nums.size();i++){
            int ele = i;
            int count = 0;
            while(ele!=0){
                if(ele%2==1) count++;
                ele = ele/2;
            }
            if(count==k) sum = sum + nums.get(i);
        }
        return sum;
    }
}