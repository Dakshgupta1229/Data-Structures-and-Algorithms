class Solution {
    public int[] pivotArray(int[] nums, int pivot) {
        ArrayList<Integer> list1 = new ArrayList<>();
        int count = 0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]<pivot) list1.add(nums[i]);
            if(nums[i]==pivot) count++;
        }
        for(int i=0;i<count;i++){
            list1.add(pivot);
        }
        for(int i=0;i<nums.length;i++){
            if(nums[i]>pivot) list1.add(nums[i]);
        }
        for(int i=0;i<list1.size();i++){
            nums[i] = list1.get(i);
        }
        
        return nums;
    }
}