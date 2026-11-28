class Solution {
    public int maximumUniqueSubarray(int[] nums) {
        Map<Integer,Integer> map = new HashMap<>();
        int i=0;
        int j=0;
        int sum = 0;
        int max_sum = 0;
        while(j<nums.length){
            if(!map.containsKey(nums[j])) map.put(nums[j],1);
            else map.put(nums[j],map.get(nums[j])+1);
            sum = sum + nums[j];
            if(map.get(nums[j])==1){
                if(max_sum<sum) max_sum = sum;
            }
            else{
                while(map.get(nums[j])>1 && i<nums.length){
                    int freq = map.get(nums[i]);
                    if(freq==1) map.remove(nums[i]);
                    else map.put(nums[i],freq-1);
                    sum = sum - nums[i];
                    i++;
                }
            }
            j++;

        }
        if(max_sum<sum) max_sum = sum;
        return max_sum;
    }
}