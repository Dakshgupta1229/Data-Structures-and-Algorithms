class Solution {
    public String mapWordWeights(String[] words, int[] weights) {
        StringBuilder str = new StringBuilder();
        for(int i=0;i<words.length;i++){
            String ss = words[i];
            int sum = 0;
            for(int j=0;j<ss.length();j++){
                int ascii = (int)(ss.charAt(j) - 97);
                sum = sum + weights[ascii];
            }
            str.append((char)(122-sum%26));
        }
        return str.toString();
    }
}