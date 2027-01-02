class Solution {
    public int[] diStringMatch(String s) {
        int[] result = new int[s.length()+1];
        int i1=0;
        int j1=s.length();
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(ch=='I'){
                result[i] = i1;
                i1++;
            }
            else{
                result[i] = j1;
                j1--;
            }
        }
        result[result.length-1] = i1;
        return result;
    }
}