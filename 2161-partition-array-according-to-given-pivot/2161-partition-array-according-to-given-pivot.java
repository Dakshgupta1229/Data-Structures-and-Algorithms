class Solution {
    public int[] pivotArray(int[] nums, int pivot) {
        int[] result = new int[nums.length];
        ArrayList<Integer> list = new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            if(nums[i]<pivot) list.add(nums[i]);
        }
        for(int i=0;i<nums.length;i++){
            if(nums[i]==pivot) list.add(nums[i]);
        }
        for(int i=0;i<nums.length;i++){
            if(nums[i]>pivot) list.add(nums[i]);
        }
        for(int i=0;i<list.size();i++){
            result[i] = list.get(i);
        }
        return result;
    }
}