class Solution {
    public String makeSmallestPalindrome(String s) {
        StringBuilder str = new StringBuilder(s);
        for(int i=0;i<=str.length()/2;i++){
            char ch1 = str.charAt(i);
            char ch2 = str.charAt(str.length()-i-1);
            if(ch1==ch2) continue;
            else{
                if(ch1<ch2) str.setCharAt(str.length()-i-1,ch1);
                else str.setCharAt(i,ch2);
            }
        }
        return str.toString();
    }
}