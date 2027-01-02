class Solution {
    public boolean isAcronym(List<String> words, String s) {
        if(words.size()>s.length() || words.size()<s.length()) return false;
        StringBuilder str = new StringBuilder();
        for(int i=0;i<words.size();i++){
            String ss = words.get(i);
            str.append(ss.charAt(0));
        }
        if(str.toString().equals(s)) return true;
        return false;
    }
}