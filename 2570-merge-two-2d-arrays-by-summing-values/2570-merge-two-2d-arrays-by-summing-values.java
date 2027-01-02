class Solution {
    public int[][] mergeArrays(int[][] nums1, int[][] nums2) {
        Map<Integer,Integer> map = new TreeMap<>();
        for(int i=0;i<nums1.length;i++){
            if(!map.containsKey(nums1[i][0])) map.put(nums1[i][0],nums1[i][1]);
            else map.put(nums1[i][0],map.get(nums1[i][0]) + nums1[i][1]);
        }
        for(int i=0;i<nums2.length;i++){
            if(!map.containsKey(nums2[i][0])) map.put(nums2[i][0],nums2[i][1]);
            else map.put(nums2[i][0],map.get(nums2[i][0])+nums2[i][1]);
        }
        int[][] result = new int[map.size()][2];
        int index = 0;
        for(Integer p:map.keySet()){
            result[index][0] = p;
            result[index][1] = map.get(p);
            index++;
        }
        return result;
    }
}