class Solution {
    public int prefixCount(String[] words, String pref) {
        int count = 0;
        for(int i=0;i<words.length;i++){
            String str = words[i];
            if(str.length()>=pref.length()){
                String prefix = str.substring(0,pref.length());
                if(prefix.equals(pref)) count++;
            }
        }
        return count;
    }
}