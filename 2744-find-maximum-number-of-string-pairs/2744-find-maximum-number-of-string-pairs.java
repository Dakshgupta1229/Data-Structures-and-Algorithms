class Solution {
    public int maximumNumberOfStringPairs(String[] words) {
        int count = 0;
        for(int i=0;i<words.length;i++){
            String str1 = words[i];
            for(int j=i+1;j<words.length;j++){
                StringBuilder str2 = new StringBuilder(words[j]);
                str2.reverse();
                if(str1.equals(str2.toString()) && !str1.equals("")){
                    count++;
                    words[j] = "";
                    break;
                }
            }
        }
        return count;
    }
}