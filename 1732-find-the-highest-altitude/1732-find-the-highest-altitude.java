class Solution {
    public int largestAltitude(int[] gain) {
        int max_val = 0;
        int start = 0;
        for(int i=0;i<gain.length;i++){
            start = start + gain[i];
            if(max_val<start) max_val = start;
        }
        return max_val;
    }
}