class Solution {
    public int[] diStringMatch(String s) {
        int[] result = new int[s.length()+1];
        Arrays.fill(result,-1);
        int index1 = 0;
        int index2 = s.length();
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='I'){
                result[i] = index1;
                index1++;
            }
            else{
                result[i] = index2;
                index2--;
            }
        }
        if(result[result.length-2]=='I') result[result.length-1] = index2;
        else result[result.length-1] = index1;
        return result;
    }
}