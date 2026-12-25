class Solution {
    public int countSubstrings(String s) {
        int count = 0;
        for(int i=0;i<s.length();i++){
            int i1=i;
            int j1=i;
            while(i1>=0 && j1<s.length() && s.charAt(i1)==s.charAt(j1)){
                count++;
                i1--;
                j1++;
            }
            i1=i;
            j1=i+1;
            while(i1>=0 && j1<s.length() && s.charAt(i1)==s.charAt(j1)){
                count++;
                i1--;
                j1++;
            }
        }
        return count;
    }
}