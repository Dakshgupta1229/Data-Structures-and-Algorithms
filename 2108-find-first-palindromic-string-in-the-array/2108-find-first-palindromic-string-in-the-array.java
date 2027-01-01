class Solution {
    public String firstPalindrome(String[] words) {
        for(int i=0;i<words.length;i++){
            String str1 = words[i];
            StringBuilder str2 = new StringBuilder(str1);
            str2.reverse();
            if(str1.equals(str2.toString())) return str1;
        }
        return "";
    }
}