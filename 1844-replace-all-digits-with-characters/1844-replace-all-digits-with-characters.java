class Solution {
    public String replaceDigits(String s) {
        StringBuilder str = new StringBuilder(s);
        for(int i=0;i<str.length();i++){
            if(i%2!=0){
                char ch = str.charAt(i-1);
                int count = (int)(str.charAt(i) - 48);
                str.setCharAt(i,(char)((int)(ch)+count));
            }
        }
        return str.toString();
    }
}