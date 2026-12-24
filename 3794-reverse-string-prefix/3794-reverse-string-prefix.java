class Solution {
    public String reversePrefix(String s, int k) {
        int i=0;
        int j=k-1;
        StringBuilder str = new StringBuilder(s);
        while(i<j){
            char ch1 = str.charAt(i);
            char ch2 = str.charAt(j);
            str.setCharAt(i,ch2);
            str.setCharAt(j,ch1);
            i++;
            j--;
        }
        return str.toString();
    }
}