class Solution {
    public List<Integer> findWordsContaining(String[] words, char x) {
        List<Integer> list = new ArrayList<>();
        for(int i=0;i<words.length;i++){
            String str = words[i];
            boolean flag = false;
            for(int j=0;j<str.length();j++){
                if(str.charAt(j)==x){
                    flag = true;
                    break;
                }
            }
            if(flag==true) list.add(i);
        }
        return list;
    }
}