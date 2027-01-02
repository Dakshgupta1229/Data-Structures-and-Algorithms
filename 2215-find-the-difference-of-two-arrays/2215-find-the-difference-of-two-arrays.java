class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> list1 = new ArrayList<>();
        List<Integer> list2 = new ArrayList<>();
        Set<Integer> set1 = new HashSet<>();
        Set<Integer> set2 = new HashSet<>();
        for(int i=0;i<nums1.length;i++) set1.add(nums1[i]);
        for(int i=0;i<nums2.length;i++) set2.add(nums2[i]);
        for(Integer p:set1){
            if(!set2.contains(p)) list1.add(p);
        }
        for(Integer p:set2){
            if(!set1.contains(p)) list2.add(p);
        }
        result.add(list1);
        result.add(list2);
        return result;
    }
}