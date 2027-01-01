class Solution {
    public int[] separateDigits(int[] nums) {
        List<Integer> list = new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            String str = Integer.toString(nums[i]);
            String[] arr = str.split("");
            for(int j=0;j<arr.length;j++){
                String ss = arr[j];
                list.add(Integer.parseInt(ss));
            }
        }
        int[] result = new int[list.size()];
        for(int i=0;i<list.size();i++){
            result[i] = list.get(i);
        }
        return result;
    }
}