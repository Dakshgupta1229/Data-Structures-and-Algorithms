class Solution {
    public String reversePrefix(String word, char ch) {
        int idx = -1;
        for(int i=0;i<word.length();i++){
            if(word.charAt(i)==ch){
                idx = i;
                break;
            }
        }
        StringBuilder str = new StringBuilder(word);
        if(idx==-1) return word;
        int i=0;
        int j=idx;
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