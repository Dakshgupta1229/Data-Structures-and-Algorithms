class Solution {
    public String rearrangeString(String s, char x, char y) {
        String str1 = "";
        String str2 = "";
        String str3 = "";
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(ch==x) str1 = str1 + ch;
            else if(ch==y) str2 = str2 + ch;
            else str3 = str3 + ch;
        }
        return str2+str1+str3;
    }
}