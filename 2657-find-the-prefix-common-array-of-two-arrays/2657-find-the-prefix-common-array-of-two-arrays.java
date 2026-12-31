class Solution {
    public int[] findThePrefixCommonArray(int[] A, int[] B) {
        int[] result = new int[A.length];
        Set<Integer> set = new HashSet<>();
        for(int i=0;i<A.length;i++){
            set.add(A[i]);
            set.add(B[i]);
            int rem = (2 *(i+1)) - set.size();
            result[i] = rem;
        }
        return result;
    }
}