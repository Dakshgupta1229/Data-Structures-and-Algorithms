class Solution {
    public int[] limitOccurrences(int[] nums, int k) {
        int[] arr = new int[100+1];
        ArrayList<Integer> list = new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            int ele = nums[i];
            arr[ele] = arr[ele] + 1;
        }
        for(int i=0;i<nums.length;i++){
            int ele = nums[i];
            if(arr[ele]!=-1){
                if(arr[ele]>=k) for(int j=0;j<k;j++) list.add(ele);
                if(arr[ele]<k) for(int j=0;j<arr[ele];j++) list.add(ele);
                arr[ele] = -1;
            }
        }
        int[] result = new int[list.size()];
        for(int i=0;i<list.size();i++){
            result[i] = list.get(i);
        }
        return result;
    }
}