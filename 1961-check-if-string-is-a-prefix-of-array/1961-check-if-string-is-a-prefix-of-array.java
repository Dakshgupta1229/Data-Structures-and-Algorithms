class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder str = new StringBuilder();
        for(int i=0;i<words.length;i++){
            String ss = words[i];
            str.append(ss);
            if(str.toString().equals(s)) return true;
            if(str.toString().length()>s.length()) return false;
        }
        return false;

    }
}