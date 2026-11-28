class Solution {
    public int maxSubarrayLength(int[] nums, int k) {
        int i=0;
        int j=0;
        int max_length = 0;
        Map<Integer,Integer> map = new HashMap<>();
        while(j<nums.length){
            if(!map.containsKey(nums[j])) map.put(nums[j],1);
            else map.put(nums[j],map.get(nums[j])+1);
            if(map.get(nums[j])<=k){
                if(max_length<j-i+1) max_length = j-i+1;
            }
            else{
                while(map.get(nums[j])>k && i<nums.length){
                    int freq = map.get(nums[i]);
                    if(freq==1) map.remove(nums[i]);
                    else map.put(nums[i],freq-1);
                    i++;
                }
            }
            j++;
        }
        if(max_length<j-i) max_length = j - i;
        return max_length;
    }
}