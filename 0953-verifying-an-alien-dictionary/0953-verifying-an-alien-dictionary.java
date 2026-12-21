class Solution {
    public boolean isAlienSorted(String[] words, String order) {
        Map<Character,Integer> map = new HashMap<>();
        for(int i=0;i<order.length();i++){
            char ch = order.charAt(i);
            map.put(ch,i);
        }
        for(int i=1;i<words.length;i++){
            String str1 = words[i-1];
            String str2 = words[i];
            boolean flag = false;
            for(int j=0;j<Math.min(str1.length(),str2.length());j++){
                char ch1 = str1.charAt(j);
                char ch2 = str2.charAt(j);
                if(ch1!=ch2){
                    int index1 = map.get(ch1);
                    int index2 = map.get(ch2);
                    if(index1>index2) return false;
                    else{
                        flag = true;
                    }
                    break;
                }
            }
            if(flag==false && str1.length()>str2.length()) return false;
        }
        return true;
    }
}