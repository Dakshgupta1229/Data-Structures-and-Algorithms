class Solution {
    public int subarraysWithKDistinct(int[] nums, int k) {
        int count = 0;
        int i=0;
        int j=0;
        Map<Integer,Integer> map = new HashMap<>();
        while(j<nums.length){
            if(!map.containsKey(nums[j])) map.put(nums[j],1);
            else map.put(nums[j],map.get(nums[j])+1);
            while(map.size()>k && i<nums.length){
                int freq = map.get(nums[i]);
                if(freq==1) map.remove(nums[i]);
                else map.put(nums[i],freq-1);
                i++;
            }
            count = count + (j-i+1);
            j++;
        }
        int count2 = 0;
        i=0;
        j=0;
        Map<Integer,Integer> map2 = new HashMap<>();
        while(j<nums.length){
            if(!map2.containsKey(nums[j])) map2.put(nums[j],1);
            else map2.put(nums[j],map2.get(nums[j])+1);
            while(map2.size()>=k && i<nums.length){
                int freq = map2.get(nums[i]);
                if(freq==1) map2.remove(nums[i]);
                else map2.put(nums[i],freq-1);
                i++;
            }
            count2 = count2 + (j-i+1);
            j++;
        }
        return count - count2;
    }
}