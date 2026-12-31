class Solution {
    public int[] findArray(int[] pref) {
        int[] prefix = new int[pref.length];
        prefix[0] = pref[0];
        for(int i=1;i<prefix.length;i++){
            prefix[i] = pref[i] ^ pref[i-1];
        }
        return prefix;
    }
}