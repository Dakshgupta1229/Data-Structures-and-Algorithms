class Solution {
    public int[] sortArrayByParityII(int[] nums) {
        ArrayList<Integer> list1 = new ArrayList<>();
        ArrayList<Integer> list2 = new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            if(nums[i]%2==0) list1.add(nums[i]);
            else list2.add(nums[i]);
        }
        int index1 = 0;
        int index2 = 0;
        for(int i=0;i<nums.length;i++){
            if(i%2==0){
                nums[i] = list1.get(index1);
                index1++;
            }
            else{
                nums[i] = list2.get(index2);
                index2++;
            }
        }
        return nums;
    }
}