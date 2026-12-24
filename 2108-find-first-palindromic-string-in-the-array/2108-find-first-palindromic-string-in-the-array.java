class Solution {
    public String firstPalindrome(String[] words) {
        for(int i=0;i<words.length;i++){
            String str = words[i];
            int i1=0;
            int j1=str.length()-1;
            boolean flag = true;
            while(i1<j1){
                if(str.charAt(i1)!=str.charAt(j1)) {
                    flag = false;
                    break;
                }
                i1++;
                j1--;
            }
            if(flag==true) return str;
        }
        return "";
    }
}