class Solution {
    public int firstMatchingIndex(String s) {
        int i=0;
        while(true){
            int j = s.length() - i - 1;
            char ch1 = s.charAt(i);
            char ch2 = s.charAt(j);
            if(ch1==ch2) return i;
            i++;
            if(i==j) break;
        }
        return -1;
    }
}