class Solution {
    public int[] findIntersectionValues(int[] nums1, int[] nums2) {
        int count1 = 0;
        int count2 = 0;
        Set<Integer> set1 = new HashSet<>();
        Set<Integer> set2 = new HashSet<>();
        for(int i=0;i<nums1.length;i++) set1.add(nums1[i]);
        for(int i=0;i<nums2.length;i++) set2.add(nums2[i]);
        for(int i=0;i<nums1.length;i++){
            if(set2.contains(nums1[i])) count1++;
        }
        for(int i=0;i<nums2.length;i++){
            if(set1.contains(nums2[i])) count2++;
        }
        return new int[]{count1,count2};
    }
}